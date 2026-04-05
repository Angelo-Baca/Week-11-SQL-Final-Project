DROP DATABASE IF EXISTS projects;
CREATE DATABASE projects;
USE projects;

CREATE TABLE project (
  project_id INT NOT NULL AUTO_INCREMENT,
  project_name VARCHAR(128) NOT NULL,
  estimated_hours DECIMAL(7,2),
  actual_hours DECIMAL(7,2),
  difficulty INT,
  notes TEXT,
  PRIMARY KEY (project_id)
);

CREATE TABLE category (
  category_id INT NOT NULL AUTO_INCREMENT,
  category_name VARCHAR(128) NOT NULL,
  PRIMARY KEY (category_id)
);

CREATE TABLE material (
  material_id INT NOT NULL AUTO_INCREMENT,
  project_id INT NOT NULL,
  material_name VARCHAR(128) NOT NULL,
  num_required INT,
  cost DECIMAL(7,2),
  PRIMARY KEY (material_id),
  CONSTRAINT fk_material_project
    FOREIGN KEY (project_id)
    REFERENCES project(project_id)
    ON DELETE CASCADE
);

CREATE TABLE step (
  step_id INT NOT NULL AUTO_INCREMENT,
  project_id INT NOT NULL,
  step_text TEXT NOT NULL,
  step_order INT NOT NULL,
  PRIMARY KEY (step_id),
  CONSTRAINT fk_step_project
    FOREIGN KEY (project_id)
    REFERENCES project(project_id)
    ON DELETE CASCADE
);

CREATE TABLE project_category (
  project_id INT NOT NULL,
  category_id INT NOT NULL,
  PRIMARY KEY (project_id, category_id),
  CONSTRAINT fk_project_category_project
    FOREIGN KEY (project_id)
    REFERENCES project(project_id)
    ON DELETE CASCADE,
  CONSTRAINT fk_project_category_category
    FOREIGN KEY (category_id)
    REFERENCES category(category_id)
    ON DELETE CASCADE
);

INSERT INTO project
  (project_name, estimated_hours, actual_hours, difficulty, notes)
VALUES
  ('Deck Remodel', 120.00, 40.00, 4, 'Replace boards and stain deck'),
  ('Kitchen Renovation', 200.00, 75.00, 5, 'Cabinets, paint, and flooring'),
  ('Garden Shed', 60.00, 10.00, 3, 'Build a small backyard shed');

INSERT INTO category (category_name)
VALUES
  ('Home Improvement'),
  ('Outdoor'),
  ('Woodworking');

INSERT INTO material (project_id, material_name, num_required, cost)
VALUES
  (1, 'Pressure-treated boards', 20, 180.00),
  (1, 'Deck screws', 5, 45.00),
  (2, 'Cabinet paint', 3, 90.00),
  (3, 'Plywood sheets', 8, 200.00);

INSERT INTO step (project_id, step_text, step_order)
VALUES
  (1, 'Remove old deck boards', 1),
  (1, 'Install new deck boards', 2),
  (2, 'Remove old cabinets', 1),
  (3, 'Build shed frame', 1);

INSERT INTO project_category (project_id, category_id)
VALUES
  (1, 1),
  (1, 2),
  (2, 1),
  (3, 2),
  (3, 3);