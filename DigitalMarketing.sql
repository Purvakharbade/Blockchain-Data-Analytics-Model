CREATE DATABASE DigitalMarketing;
USE DigitalMarketing;
CREATE TABLE ad_events (
    id INT AUTO_INCREMENT PRIMARY KEY,
    ad_id VARCHAR(50),
    impressions INT,
    clicks INT,
    fraud_clicks INT,
    ctr DOUBLE,
    analytics_hash VARCHAR(255),
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
SELECT * FROM ad_events;