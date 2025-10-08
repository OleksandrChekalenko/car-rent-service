-- Seed capacities (PostgreSQL upsert)
INSERT INTO capacities (car_type, capacity) VALUES ('SEDAN', 5)
ON CONFLICT (car_type) DO UPDATE SET capacity = EXCLUDED.capacity;
INSERT INTO capacities (car_type, capacity) VALUES ('SUV', 3)
ON CONFLICT (car_type) DO UPDATE SET capacity = EXCLUDED.capacity;
INSERT INTO capacities (car_type, capacity) VALUES ('VAN', 2)
ON CONFLICT (car_type) DO UPDATE SET capacity = EXCLUDED.capacity;
