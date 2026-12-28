package com.alpineguide;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class GuideApiRegressionTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ObjectMapper mapper;

    private String unique(String prefix) {
        return prefix + "_" + UUID.randomUUID().toString().substring(0, 8);
    }

    private long createCrag(String name) throws Exception {
        String body = "{\"name\":\"" + name + "\",\"massif\":\"Bucegi\",\"country\":\"Romania\"}";
        String res = mvc.perform(post("/api/crags")
                        .contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        return mapper.readTree(res).get("id").asLong();
    }

    private long createRoute(long cragId, String name) throws Exception {
        String body = "{\"name\":\"" + name + "\",\"openedBy\":\"Tester\",\"yearOpened\":1990}";
        String res = mvc.perform(post("/api/crags/" + cragId + "/routes")
                        .contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        return mapper.readTree(res).get("id").asLong();
    }

    private String pitchJson(int grade, double length) {
        return "{\"description\":\"test pitch\",\"imageUrl\":\"http://example.com/p.jpg\","
                + "\"grade\":" + grade + ",\"lengthMeters\":" + length + "}";
    }

    @Test
    void addCragReturnsCreatedAndCanBeRead() throws Exception {
        String name = unique("Crag");
        long id = createCrag(name);

        mvc.perform(get("/api/crags/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value(name));
    }

    @Test
    void missingCragReturns404() throws Exception {
        mvc.perform(get("/api/crags/999999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void pitchNumberIsAssignedAutomatically() throws Exception {
        long routeId = createRoute(createCrag(unique("Crag")), unique("Route"));

        mvc.perform(post("/api/routes/" + routeId + "/pitches")
                        .contentType(MediaType.APPLICATION_JSON).content(pitchJson(5, 30.0)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.pitchNumber").value(1));

        mvc.perform(post("/api/routes/" + routeId + "/pitches")
                        .contentType(MediaType.APPLICATION_JSON).content(pitchJson(6, 20.0)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.pitchNumber").value(2));
    }

    @Test
    void routeSearchReturnsGradeAndLength() throws Exception {
        String routeName = unique("RegRoute");
        long routeId = createRoute(createCrag(unique("Crag")), routeName);

        mvc.perform(post("/api/routes/" + routeId + "/pitches")
                .contentType(MediaType.APPLICATION_JSON).content(pitchJson(7, 40.0)));
        mvc.perform(post("/api/routes/" + routeId + "/pitches")
                .contentType(MediaType.APPLICATION_JSON).content(pitchJson(4, 10.0)));

        mvc.perform(get("/api/routes/search").param("q", routeName))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].routeName").value(routeName))
                .andExpect(jsonPath("$[0].maxGrade").value(7))
                .andExpect(jsonPath("$[0].totalLengthMeters").value(50.0));
    }

    @Test
    void summaryAndStatsEndpointsRespond() throws Exception {
        long cragId = createCrag(unique("Crag"));
        long routeId = createRoute(cragId, unique("Route"));

        mvc.perform(get("/api/routes/" + routeId + "/summary")).andExpect(status().isOk());
        mvc.perform(get("/api/crags/" + cragId + "/summary")).andExpect(status().isOk());
        mvc.perform(get("/api/stats")).andExpect(status().isOk());
    }

    @Test
    void deletedCragIsGone() throws Exception {
        long id = createCrag(unique("Crag"));

        mvc.perform(delete("/api/crags/" + id)).andExpect(status().isNoContent());
        mvc.perform(get("/api/crags/" + id)).andExpect(status().isNotFound());
    }
}