DROP DATABASE IF EXISTS smart_project_planner;
CREATE DATABASE smart_project_planner;
USE smart_project_planner;

DROP TABLE IF EXISTS app_user;
DROP TABLE IF EXISTS project;
DROP TABLE IF EXISTS sub_project;
DROP TABLE IF EXISTS task;
DROP TABLE IF EXISTS sub_task;
DROP TABLE IF EXISTS person;
DROP TABLE IF EXISTS staff;

CREATE TABLE IF NOT EXISTS app_user
(
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL ,
    is_admin BOOLEAN,
    password_hash VARCHAR(255) NOT NULL

);

CREATE TABLE IF NOT EXISTS project
(
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    start_date DATE,
    end_date DATE,
    description TEXT(1000),
    raw_material FLOAT,
    post_producer INT,
    FOREIGN KEY(post_producer) REFERENCES app_user(id)
);

CREATE TABLE IF NOT EXISTS sub_project
(
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    start_date DATE,
    end_date DATE,
    description TEXT(1000),
    project_id INT,
    FOREIGN KEY (project_id) REFERENCES project(id)

);

CREATE TABLE IF NOT EXISTS task
(
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    start_date DATE,
    end_date DATE,
    description TEXT(1000),
    subproject_id INT,
    FOREIGN KEY (subproject_id) REFERENCES sub_project(id)
);

CREATE TABLE IF NOT EXISTS sub_task
(
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    start_date DATE,
    end_date DATE,
    description TEXT(1000),
    task_id INT,
    FOREIGN KEY (task_id) REFERENCES task(id)
);

CREATE TABLE IF NOT EXISTS person
(
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    role VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS staff
(
    person_id INT,
    project_id INT,
    work_hours FLOAT,
    weeks_hired FLOAT,
    PRIMARY KEY (person_id, project_id),
    FOREIGN KEY (person_id) REFERENCES person(id),
    FOREIGN KEY (project_id) REFERENCES project(id)
);

CREATE TABLE IF NOT EXISTS  task_assignee
(
    person_id INT,
    task_id INT,
    PRIMARY KEY (person_id, task_id),
    FOREIGN KEY (person_id) REFERENCES person(id),
    FOREIGN KEY (task_id) REFERENCES task(id)
);

CREATE TABLE IF NOT EXISTS  subtask_assignee
(
    person_id INT,
    subtask_id INT,
    PRIMARY KEY (person_id, subtask_id),
    FOREIGN KEY (person_id) REFERENCES person(id),
    FOREIGN KEY (subtask_id) REFERENCES sub_task(id)
);