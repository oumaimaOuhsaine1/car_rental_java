
-- Supprimer la base si elle existe déjà
DROP DATABASE IF EXISTS car_rental_db;

-- Créer la base de données
CREATE DATABASE car_rental_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- Utiliser la base de données
USE car_rental_db;

CREATE TABLE vehicles (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          brand VARCHAR(100) NOT NULL COMMENT 'Marque du véhicule (ex: Toyota, Ford)',
                          model VARCHAR(100) NOT NULL COMMENT 'Modèle du véhicule (ex: Corolla, Fiesta)',
                          daily_rate DECIMAL(10, 2) NOT NULL COMMENT 'Tarif journalier de location',
                          available BOOLEAN NOT NULL DEFAULT TRUE COMMENT 'Disponibilité (true = disponible, false = loué)',
                          last_service_date DATE COMMENT 'Date du dernier entretien',
                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT 'Date de création',
                          updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Date de mise à jour'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Table des véhicules de la flotte';



INSERT INTO vehicles (brand, model, daily_rate, available, last_service_date) VALUES
                                                                                  ('Toyota', 'Corolla', 50.00, TRUE, '2024-12-15'),
                                                                                  ('Ford', 'Fiesta', 45.00, FALSE, '2024-11-20'),
                                                                                  ('Honda', 'Civic', 55.00, TRUE, '2025-01-10'),
                                                                                  ('Renault', 'Clio', 40.00, FALSE, '2024-10-05'),
                                                                                  ('BMW', 'Serie 3', 80.00, TRUE, '2025-01-01'),
                                                                                  ('Mercedes', 'Classe A', 85.00, TRUE, '2024-12-28'),
                                                                                  ('Peugeot', '208', 38.00, FALSE, '2024-09-15'),
                                                                                  ('Volkswagen', 'Golf', 52.00, TRUE, '2024-11-30');

SELECT
    COUNT(*) as total_vehicles,
    SUM(CASE WHEN available = TRUE THEN 1 ELSE 0 END) as available_vehicles,
    SUM(CASE WHEN available = FALSE THEN 1 ELSE 0 END) as rented_vehicles
FROM vehicles;

-- Requêtes utiles pour tester


SELECT * FROM vehicles ORDER BY id;

SELECT * FROM vehicles WHERE available = TRUE;

SELECT brand, model, daily_rate, available
FROM vehicles
ORDER BY daily_rate ASC;

SELECT brand, model, last_service_date,
       DATEDIFF(CURDATE(), last_service_date) as days_since_service
FROM vehicles
WHERE DATEDIFF(CURDATE(), last_service_date) > 60
ORDER BY last_service_date ASC;