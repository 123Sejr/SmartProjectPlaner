INSERT INTO app_user (id, name, is_admin, password_hash)
VALUES (1,'Jakob', true, 123456),
       (2, 'Post Producer', false, 654321);


INSERT INTO project (id, name, start_date, end_date, description, post_producer)
VALUES (1,'Reklame', '2027-01-20', '2027-06-01', 'Dette er en detaljeret beskrivelse af projektet.', 2);


INSERT INTO sub_project (id, name, start_date, end_date, description, project_id)
VALUES (1, 'Optagelser', '2027-02-01', '2027-02-07', 'Dette er en beskrivelse af optagelses perioden', 1),
       (2, 'Klip', '2027-02-08',  '2027-03-14', 'Dette er en beskrivelse af klippe perioden', 1),
       (3, 'VFX', '2027-03-15', '2027-04-18', 'Beskriver VFX perioden', 1),
        (4, 'Conforming/Online', '2027-04-19', '2027-05-02', 'Beskrivelse af Conforming/Online perioden', 1),
        (5,'Color grading', '2027-04-03', '2027-04-16', 'Beskrivelse af Color grading perioden', 1);


INSERT INTO task (id, name, start_date, end_date, description, subproject_id)
VALUES (1,'1. gennemklip', '2027-02-08',  '2027-02-14', 'Dette er første gennemklip', 2),
       (2,'2. gennemklip', '2027-02-15',  '2027-02-28', 'Dette er anden gennemklip', 2),
       (3,'Første dag med optagelser', '2027-01-08',  '2027-02-05', 'Så skal der optages!', 1);


INSERT INTO sub_task (name, start_date, end_date, description, task_id)
VALUES ('Delopgave til første gennemklip', '2027-02-09', '2027-02-10', 'Beskrivelse af delopgave', 1);


INSERT INTO person (id, name, role)
VALUES (1,'Dan', 'Klipper');


INSERT INTO staff (person_id, task_id)
VALUES (1, 1);