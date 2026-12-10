INSERT INTO app_user (id, name, is_admin, password_hash)
VALUES (1, 'Jakob', true, 123456),
       (2, 'Stine', false, 654321),
       (3, 'Clara', false, 654321),
       (4, 'Ilena', false, 654321);


INSERT INTO project (id, name, start_date, end_date, description, raw_material, post_producer)
VALUES (1, 'Kagemix Reklame', '2026-12-01', '2027-01-12', 'En hjertevarm reklame for kagemix.', 15, 2),
       (2, '1. Dan', '2027-04-05', '2027-09-11', 'En kortfilm om Dans rejse til 1. dan graden i karate.', 0, 3),
       (3, 'Agent 67', '2027-06-28', '2028-10-12', 'Børnefilm om den uheldige agent 67 og hans eventyr.', 0, 2),
       (4, 'Hoplittens rejse', '2028-06-02', '2029-02-04', 'Spillefilm om en hoplits rejse til Troja.', 0, 4);


INSERT INTO sub_project (id, name, start_date, end_date, description, project_id)
VALUES (1, 'Optagelser', '2026-12-01', '2026-12-21', 'Optagelser i december.', 1),
       (2, 'Klip', '2026-12-08', '2027-01-02', 'Hyggeligt, low-key vibe.', 1),
       (3, 'Color grading', '2027-01-04', '2027-01-12', 'Reklamen skal have varme undertoner.', 1),
       (4, 'Color grading', '2027-08-03', '2027-09-05', 'Høj kontrast bruges til at bringe det sortebælte i fokus.', 2),
       (5, 'Optagelser', '2027-04-05', '2027-05-27', 'Optagelsesperioden følger Dan op til gradueringen.', 2),
       (6, 'Klip', '2027-04-23', '2027-06-01', 'Skal have et dokumentarisk look.', 2),
       (7, 'Conforming/Online', '2027-08-19', '2027-09-11', 'Vigtig deadline!!!', 2),
       (8, 'Color grading', '2027-04-03', '2027-04-16', 'Flashback scener er i sort/hvid.', 3),
       (9, 'Optagelser', '2027-06-28', '2028-06-07', 'Skydes primært på set.', 3),
       (10, 'Klip', '2027-07-08', '2028-09-08', '', 3),
       (11, 'VFX', '2028-01-11', '2028-10-08', 'Action scener med greenscreen er et særligt fokus.', 4),
       (12, 'Conforming', '2028-9-19', '2028-10-12', '', 4),
       (13, 'Optagelser', '2028-06-02', '2028-12-04', 'Optagelser foregår delvist i Danmark, delvist i Bulgarien.', 4),
       (14, 'Color grading', '2029-01-13', '2029-02-01', 'Beskrivelse af Color grading perioden', 4),
       (15, 'Klip', '2028-06-22', '2029-01-29', '', 4);


INSERT INTO task (id, name, start_date, end_date, description, subproject_id)
VALUES (1, '1. gennemklip', '2026-12-08', '2027-01-14', 'Dette er første gennemklip', 2),
       (2, 'Klip car chase sekvens', '2027-07-08', '2027-09-12', 'Vigtigt at bilmærket er tydeligt pga sponsorship deal', 10),
       (3, 'Flashback scener i sort/hvid', '2027-04-07', '2027-04-12', '',8),
       (4, 'Klargøring af første materiale', '2026-12-08', '2026-12-10', 'Forbered det første råmateriale til klipperen', 2),
       (5, 'DETTE ER EN FEJL! SLET MIG!','2027-06-28', '2028-10-12', 'FEJL',9);

INSERT INTO sub_task (name, description, task_id)
VALUES ('Delopgave til første gennemklip', 'Beskrivelse af delopgave', 1);

INSERT INTO person (id, name, role)
VALUES (1, 'Dan', 'Klipper'),
       (2, 'Peder', 'Klippeassistent'),
       (3, 'Anders And', 'VFX artist'),
       (4, 'Nora', 'Klipper'),
       (5, 'Boris', 'Klippeassistent'),
       (6, 'Vibeke', 'VFX artist'),
       (7, 'Findus', 'Klipper'),
       (8, 'Rune', 'Colorist');


INSERT INTO staff (person_id, project_id, work_hours, weeks_hired)
VALUES (1, 1, 37, 4),
       (5, 1, 37,4),
       (4, 2, 20, 10),
       (2, 2, 16, 10),
       (3, 3, 37, 14),
       (7, 3, 37, 20),
       (5, 3, 37, 20);

INSERT INTO task_assignee (person_id, task_id)
VALUES (1, 1),
       (7, 2),
       (8,3),
       (5, 4);

INSERT INTO subtask_assignee (person_id, subtask_id)
VALUES (1,1);
