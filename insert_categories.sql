-- SQL Script to insert initial categories
-- Table: Categories (id, name)

INSERT INTO Categories (id, name) VALUES (1, 'Country')
  ON DUPLICATE KEY UPDATE name = 'Country';

INSERT INTO Categories (id, name) VALUES (2, 'City')
  ON DUPLICATE KEY UPDATE name = 'City';

INSERT INTO Categories (id, name) VALUES (3, 'State')
  ON DUPLICATE KEY UPDATE name = 'State';

INSERT INTO Categories (id, name) VALUES (4, 'Car')
  ON DUPLICATE KEY UPDATE name = 'Car';

INSERT INTO Categories (id, name) VALUES (5, 'Company')
  ON DUPLICATE KEY UPDATE name = 'Company';
