INSERT INTO room (name, building, capacity, equipment, restricted) VALUES
    ('Salle A1', 'Bloc A', 30, 'projecteur, tableau blanc, Wi-Fi', FALSE),
    ('Salle A2', 'Bloc A', 40, 'projecteur, tableau blanc, climatisation', FALSE),
    ('Salle B1', 'Bloc B', 20, 'tableau blanc, prises électriques, Wi-Fi', FALSE),
    ('Salle de travail 1', 'Bibliothèque', 8, 'tableau blanc, prises électriques', FALSE),
    ('Amphi 1', 'Bloc principal', 150, 'projecteur, système audio, climatisation', FALSE),
    ('Labo informatique 1', 'Bloc C', 25, 'postes informatiques, projecteur, climatisation', TRUE),
    ('Salle de réunion', 'Administration', 12, 'écran interactif, visioconférence, Wi-Fi', TRUE),
    ('Salle des professeurs', 'Administration', 15, 'projecteur, Wi-Fi, climatisation', TRUE)
ON CONFLICT (name) DO UPDATE SET
    building = EXCLUDED.building,
    capacity = EXCLUDED.capacity,
    equipment = EXCLUDED.equipment,
    restricted = EXCLUDED.restricted;
