-- Car type capacities
CREATE TABLE IF NOT EXISTS capacities (
  car_type VARCHAR(16) PRIMARY KEY,
  capacity INT NOT NULL
);

-- Per-day usage counters
CREATE TABLE IF NOT EXISTS reservations_usage (
  id UUID PRIMARY KEY,
  car_type VARCHAR(16) NOT NULL,
  usage_date DATE NOT NULL,
  used INT NOT NULL,
  UNIQUE (car_type, usage_date)
);

-- Reservations (identity of bookings)
CREATE TABLE IF NOT EXISTS reservations (
  id UUID PRIMARY KEY,
  car_type VARCHAR(16) NOT NULL,
  start_datetime TIMESTAMP NOT NULL,
  days INT NOT NULL,
  status VARCHAR(16) NOT NULL DEFAULT 'CONFIRMED',
  created_at TIMESTAMP NOT NULL DEFAULT now()
);

-- Reservation days (one row per day in the reservation range)
CREATE TABLE IF NOT EXISTS reservation_days (
  id UUID PRIMARY KEY,
  reservation_id UUID NOT NULL REFERENCES reservations(id) ON DELETE CASCADE,
  usage_date DATE NOT NULL,
  UNIQUE (reservation_id, usage_date)
);

CREATE INDEX IF NOT EXISTS idx_reservation_days_date ON reservation_days(usage_date);


