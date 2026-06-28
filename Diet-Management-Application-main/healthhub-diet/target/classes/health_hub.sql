create database healthhub_diet_db;
use healthhub_diet_db;

<<<<<<< HEAD
CREATE TABLE food_items (
  id CHAR(36) PRIMARY KEY,
  name VARCHAR(255) NOT NULL,
  brand VARCHAR(255),
  serving_size_g DECIMAL(7,2),
  calories_per_100g DECIMAL(8,2),
  proteins_g_per_100g DECIMAL(7,2),
  carbs_g_per_100g DECIMAL(7,2),
  fats_g_per_100g DECIMAL(7,2),
  fiber_g_per_100g DECIMAL(7,2),
  external_id VARCHAR(255),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY uniq_food_name_brand (name, brand)  
);

CREATE TABLE meals (
  id CHAR(36) PRIMARY KEY,
  user_id CHAR(36) NOT NULL,
  food_item_id CHAR(36) NOT NULL,
  quantity_g DECIMAL(7,2) NOT NULL,
  meal_type ENUM('BREAKFAST', 'LUNCH', 'DINNER', 'SNACK') DEFAULT 'SNACK',
  total_calories DECIMAL(9,2) NOT NULL,     -- regular column, NOT generated
  notes TEXT,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (food_item_id) REFERENCES food_items(id)
);



=======
create table food_items(
  id char(36) primary key,
  username varchar(255) not null,
  brand varchar(255),
  serving_size_g decimal(7,2),
  calories_per_100g decimal(8,2),
  proteins_g_per_100g decimal(7,2),
  carbs_g_per_100g decimal(7,2),
  fats_g_per_100g decimal(7,2),
  fiber_g_per_100g decimal(7,2),
  external_id varchar(255),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE meals (
    id CHAR(36) PRIMARY KEY,
    user_id CHAR(36) NOT NULL, 
    food_item_name VARCHAR(255) NOT NULL, 
    meal_type ENUM('BREAKFAST', 'LUNCH', 'DINNER', 'SNACK') DEFAULT 'SNACK',
    total_calories DECIMAL(9,2),
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
>>>>>>> 47d3e0cc4563f635487c66115b4cf8ff1af9219a
