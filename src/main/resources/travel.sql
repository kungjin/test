CREATE DATABASE IF NOT EXISTS travelapp
	CHARACTER SET utf8mb4
	COLLATE utf8mb4_general_ci;
	
	USE travelapp;
	
-- 여행 리스트 테이블 
CREATE TABLE travel (
	id BIGINT AUTO_INCREMENT PRIMARY KEY,
	departure VARCHAR(3) NOT NULL,
	arrival VARCHAR(3) NOT NULL,
	outbound_flight VARCHAR(10) NULL,
	return_flight VARCHAR(10) NULL,
	departure_date DATE NOT NULL,
	return_date DATE NULL,
	traveler_count TINYINT UNSIGNED NOT NULL DEFAULT 1,
	seat_class ENUM('ECONOMY','BUSINESS','FIRST') NOT NULL DEFAULT 'ECONOMY',
	
	notes VARCHAR(200) NULL,
	created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
	updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  CONSTRAINT chk_dep_arr CHECK (departure <> arrival)
) ENGINE=INNODB;


INSERT INTO travel
(departure, arrival, outbound_flight, return_flight, departure_date, return_date, traveler_count, seat_class, notes)
VALUES
('ICN','NRT','KE703','KE704','2025-11-10','2025-11-14',2,'ECONOMY','도쿄 3박4일'),
('GMP','KIX','OZ112','OZ113','2025-12-01','2025-12-05',1,'BUSINESS','오사카 출장'),
('ICN','HND','JL094',NULL,'2025-11-20',NULL,1,'ECONOMY','도쿄 편도');



















