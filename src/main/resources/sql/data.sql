INSERT INTO app_user (id, name, is_admin, password_hash)
VALUES (1,'Jakob', true, 123456),
       (2, 'Stine', false, 654321),
       (3, 'Clara', false, 654321),
       (4, 'Ilena', false, 654321);


    INSERT INTO project (id, name, start_date, end_date, description, raw_material, post_producer)
VALUES (1,'Kagemix Reklame', '2026-12-01', '2027-06-01', 'En hjertevarm reklame for kagemix.', 15, 2),
       (2,'1. Dan', '2027-04-05', '2027-09-11', 'En kortfilm om Dans rejse til 1. dan graden i karate.',0, 3),
       (3,'Agent 67', '2027-11-28', '2028-10-12', 'Børnefilm om den uheldige agent 67 og hans eventyr.', 0, 2),
       (4,'Hoplittens rejse', '2028-11-02', '2029-02-04', 'Spillefilm om en hoplits rejse til Troja..', 0, 4);


INSERT INTO sub_project (id, name, start_date, end_date, description, project_id)
VALUES (1, 'Optagelser', '2027-02-01', '2027-02-07', 'Dette er en beskrivelse af optagelses perioden', 1),
       (2, 'Klip', '2027-02-08',  '2027-03-14', 'Dette er en beskrivelse af klippe perioden', 1),
       (3, 'VFX', '2027-03-15', '2027-04-18', 'Beskriver VFX perioden', 1),
        (4, 'Conforming/Online', '2027-04-19', '2027-05-02', 'Beskrivelse af Conforming/Online perioden', 1),
        (5,'Color grading', '2027-04-03', '2027-04-16', 'Beskrivelse af Color grading perioden', 1);


INSERT INTO task (id, name, start_date, end_date, description, subproject_id)
VALUES (1,'1. gennemklip', '2027-02-08',  '2027-02-14', 'Dette er første gennemklip', 2);


INSERT INTO sub_task (name, start_date, end_date, description, task_id)
VALUES ('Delopgave til første gennemklip', '2027-02-09', '2027-02-10', 'Beskrivelse af delopgave', 1);


INSERT INTO person (id, name, role)
VALUES (1,'Dan', 'Klipper');


INSERT INTO staff (person_id, staff.project_id)
VALUES (1, 1);