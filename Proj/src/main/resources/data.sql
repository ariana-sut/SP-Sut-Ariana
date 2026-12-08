INSERT INTO crag (name, massif, country) VALUES ('Piatra Craiului', 'Carpatii Meridionali', 'Romania');
INSERT INTO crag (name, massif, country) VALUES ('Bucegi', 'Carpatii Meridionali', 'Romania');
INSERT INTO crag (name, massif, country) VALUES ('Fagaras', 'Carpatii Meridionali', 'Romania');
INSERT INTO crag (name, massif, country) VALUES ('Retezat', 'Carpatii Meridionali', 'Romania');
INSERT INTO crag (name, massif, country) VALUES ('Chamonix', 'Masivul Mont Blanc', 'Franta');
INSERT INTO crag (name, massif, country) VALUES ('Dolomiti', 'Alpii Dolomiti', 'Italia');

INSERT INTO route (name, opened_by, year_opened, crag_id) VALUES ('Creasta Nordica', 'Maria Ionescu', 1972, (SELECT id FROM crag WHERE name = 'Piatra Craiului'));
INSERT INTO route (name, opened_by, year_opened, crag_id) VALUES ('Peretele Vestic', 'Andrei Dumitru', 1998, (SELECT id FROM crag WHERE name = 'Piatra Craiului'));
INSERT INTO route (name, opened_by, year_opened, crag_id) VALUES ('Diedrul Mare', 'Vlad Marin', 1983, (SELECT id FROM crag WHERE name = 'Piatra Craiului'));
INSERT INTO route (name, opened_by, year_opened, crag_id) VALUES ('Valea Albastra', 'Radu Stan', 1965, (SELECT id FROM crag WHERE name = 'Bucegi'));
INSERT INTO route (name, opened_by, year_opened, crag_id) VALUES ('Turnul Rosu', 'Elena Pop', 2005, (SELECT id FROM crag WHERE name = 'Bucegi'));
INSERT INTO route (name, opened_by, year_opened, crag_id) VALUES ('Creasta Sudica', 'Mihai Dobre', 1991, (SELECT id FROM crag WHERE name = 'Bucegi'));
INSERT INTO route (name, opened_by, year_opened, crag_id) VALUES ('Peretele Nordic', 'Cristian Lazar', 2010, (SELECT id FROM crag WHERE name = 'Fagaras'));
INSERT INTO route (name, opened_by, year_opened, crag_id) VALUES ('Muchia Lunga', 'Ana Barbu', 1978, (SELECT id FROM crag WHERE name = 'Fagaras'));
INSERT INTO route (name, opened_by, year_opened, crag_id) VALUES ('Diedrul Glaciar', 'Tudor Neagu', 2001, (SELECT id FROM crag WHERE name = 'Retezat'));
INSERT INTO route (name, opened_by, year_opened, crag_id) VALUES ('Muchia Alpina', 'Jean Moreau', 1955, (SELECT id FROM crag WHERE name = 'Chamonix'));
INSERT INTO route (name, opened_by, year_opened, crag_id) VALUES ('Peretele de Granit', 'Luc Dupont', 1989, (SELECT id FROM crag WHERE name = 'Chamonix'));
INSERT INTO route (name, opened_by, year_opened, crag_id) VALUES ('Spigolo Sud', 'Marco Rossi', 1970, (SELECT id FROM crag WHERE name = 'Dolomiti'));

INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (1, 'Start pe creasta ingusta', 3, 35, (SELECT id FROM route WHERE name = 'Creasta Nordica'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (2, 'Pasaj pe placa umeda', 5, 40, (SELECT id FROM route WHERE name = 'Creasta Nordica'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (3, 'Camin vertical', 7, 30, (SELECT id FROM route WHERE name = 'Creasta Nordica'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (4, 'Iesire pe varf', 4, 25, (SELECT id FROM route WHERE name = 'Creasta Nordica'));

INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (1, 'Fisura strapunsa', 6, 50, (SELECT id FROM route WHERE name = 'Peretele Vestic'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (2, 'Traversare expusa', 7, 35, (SELECT id FROM route WHERE name = 'Peretele Vestic'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (3, 'Surplomb final', 9, 45, (SELECT id FROM route WHERE name = 'Peretele Vestic'));

INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (1, 'Diedru de start', 5, 40, (SELECT id FROM route WHERE name = 'Diedrul Mare'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (2, 'Fisura larga', 6, 45, (SELECT id FROM route WHERE name = 'Diedrul Mare'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (3, 'Acoperis', 8, 30, (SELECT id FROM route WHERE name = 'Diedrul Mare'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (4, 'Platforma de relai', 3, 20, (SELECT id FROM route WHERE name = 'Diedrul Mare'));

INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (1, 'Panta de zapada', 2, 50, (SELECT id FROM route WHERE name = 'Valea Albastra'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (2, 'Perete rupt', 4, 40, (SELECT id FROM route WHERE name = 'Valea Albastra'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (3, 'Cascada inghetata', 6, 35, (SELECT id FROM route WHERE name = 'Valea Albastra'));

INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (1, 'Placa de start', 5, 30, (SELECT id FROM route WHERE name = 'Turnul Rosu'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (2, 'Fisura in V', 7, 40, (SELECT id FROM route WHERE name = 'Turnul Rosu'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (3, 'Surplomb mic', 8, 25, (SELECT id FROM route WHERE name = 'Turnul Rosu'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (4, 'Iesire pe creasta', 5, 35, (SELECT id FROM route WHERE name = 'Turnul Rosu'));

INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (1, 'Muchie usoara', 3, 45, (SELECT id FROM route WHERE name = 'Creasta Sudica'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (2, 'Pasaj aerian', 4, 40, (SELECT id FROM route WHERE name = 'Creasta Sudica'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (3, 'Placa cu prize mici', 5, 35, (SELECT id FROM route WHERE name = 'Creasta Sudica'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (4, 'Fisura finala', 6, 30, (SELECT id FROM route WHERE name = 'Creasta Sudica'));

INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (1, 'Rampa inclinata', 4, 45, (SELECT id FROM route WHERE name = 'Peretele Nordic'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (2, 'Traversare pe polita', 5, 35, (SELECT id FROM route WHERE name = 'Peretele Nordic'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (3, 'Peretele vertical', 8, 40, (SELECT id FROM route WHERE name = 'Peretele Nordic'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (4, 'Fisura finala', 9, 30, (SELECT id FROM route WHERE name = 'Peretele Nordic'));

INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (1, 'Muchie aeriana', 4, 40, (SELECT id FROM route WHERE name = 'Muchia Lunga'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (2, 'Turn de stanca', 6, 45, (SELECT id FROM route WHERE name = 'Muchia Lunga'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (3, 'Ultimul pas', 5, 30, (SELECT id FROM route WHERE name = 'Muchia Lunga'));

INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (1, 'Diedru umed', 6, 40, (SELECT id FROM route WHERE name = 'Diedrul Glaciar'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (2, 'Placa lisa', 8, 35, (SELECT id FROM route WHERE name = 'Diedrul Glaciar'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (3, 'Creasta de iesire', 4, 40, (SELECT id FROM route WHERE name = 'Diedrul Glaciar'));

INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (1, 'Zapada si gheata', 3, 60, (SELECT id FROM route WHERE name = 'Muchia Alpina'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (2, 'Perete mixt', 6, 45, (SELECT id FROM route WHERE name = 'Muchia Alpina'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (3, 'Turn de granit', 8, 40, (SELECT id FROM route WHERE name = 'Muchia Alpina'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (4, 'Creasta finala', 5, 50, (SELECT id FROM route WHERE name = 'Muchia Alpina'));

INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (1, 'Fisura de start', 7, 35, (SELECT id FROM route WHERE name = 'Peretele de Granit'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (2, 'Placa tehnica', 8, 40, (SELECT id FROM route WHERE name = 'Peretele de Granit'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (3, 'Surplomb', 9, 30, (SELECT id FROM route WHERE name = 'Peretele de Granit'));

INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (1, 'Placa de calcar', 5, 45, (SELECT id FROM route WHERE name = 'Spigolo Sud'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (2, 'Camin', 6, 40, (SELECT id FROM route WHERE name = 'Spigolo Sud'));
INSERT INTO pitch (pitch_number, description, grade, length_meters, route_id) VALUES (3, 'Muchie finala', 7, 35, (SELECT id FROM route WHERE name = 'Spigolo Sud'));