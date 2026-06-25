-- UrbanAI Database Setup Script
-- PostgreSQL Database for Smart City Optimization Platform

-- STEP 1: Create Database (if not exists)
-- Note: Run this as superuser/postgres role
-- CREATE DATABASE urbanai_db;

-- STEP 2: Connect to urbanai_db before running the rest

-- STEP 3: Drop old table (if exists) and create new UrbanAI_Roads table
DROP TABLE IF EXISTS UrbanAI_Traffic;
DROP TABLE IF EXISTS UrbanAI_Roads;

CREATE TABLE IF NOT EXISTS UrbanAI_Roads (
    road_id INT PRIMARY KEY,
    source_node INT NOT NULL,
    dest_node INT NOT NULL,
    distance_km DECIMAL(5,1) NOT NULL,
    vehicle_count INT NOT NULL
);

-- STEP 4: Create UrbanAI_Assets Table
CREATE TABLE IF NOT EXISTS UrbanAI_Assets (
    asset_id INT PRIMARY KEY,
    asset_name VARCHAR(100) NOT NULL,
    location VARCHAR(100) NOT NULL,
    asset_type VARCHAR(50) NOT NULL
);

-- STEP 5: Insert Sample Road Data
INSERT INTO UrbanAI_Roads (road_id, source_node, dest_node, distance_km, vehicle_count) VALUES
(1, 0, 1, 4.0, 850),     -- Road 1: HQ to Zone A, 4.0 km, MEDIUM
(2, 0, 2, 2.0, 450),     -- Road 2: HQ to Zone B, 2.0 km, LOW
(3, 1, 2, 1.0, 1200),    -- Road 3: Zone A to Zone B, 1.0 km, HIGH
(4, 1, 3, 5.0, 300),     -- Road 4: Zone A to Zone C, 5.0 km, LOW
(5, 2, 3, 8.0, 700),     -- Road 5: Zone B to Zone C, 8.0 km, MEDIUM
(6, 2, 4, 10.0, 200),    -- Road 6: Zone B to Zone D, 10.0 km, LOW
(7, 3, 4, 2.0, 900),     -- Road 7: Zone C to Zone D, 2.0 km, MEDIUM
(8, 3, 5, 3.0, 600),     -- Road 8: Zone C to Zone E, 3.0 km, MEDIUM
(9, 4, 5, 4.0, 100);     -- Road 9: Zone D to Zone E, 4.0 km, LOW

-- Sample Asset Data
INSERT INTO UrbanAI_Assets (asset_id, asset_name, location, asset_type) VALUES
(1, 'Traffic Light 1', 'Main Street', 'Traffic Control'),
(2, 'Street Lamp 1', 'Downtown', 'Lighting'),
(3, 'CCTV Camera 1', 'Highway', 'Surveillance');

-- STEP 6: Verify Data
SELECT * FROM UrbanAI_Roads;
SELECT * FROM UrbanAI_Assets;

-- STEP 7: Verify Counts
SELECT COUNT(*) as RoadCount FROM UrbanAI_Roads;
SELECT COUNT(*) as AssetCount FROM UrbanAI_Assets;

-- STEP 8: Test Queries
-- Test get all roads
SELECT * FROM UrbanAI_Roads;
-- Test get all assets
SELECT * FROM UrbanAI_Assets;
-- Test distinct nodes for graph
SELECT DISTINCT source_node AS node FROM UrbanAI_Roads
UNION
SELECT DISTINCT dest_node AS node FROM UrbanAI_Roads
ORDER BY node;
