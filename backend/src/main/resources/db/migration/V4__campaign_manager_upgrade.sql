-- =============================================================================
-- SSM — Campaign Manager Upgrade
-- Flyway Migration: V4__campaign_manager_upgrade.sql
-- =============================================================================

-- 1. Add campaign fields to advertisements
SET @sql_ad1 = (SELECT IF((SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA='tsosm_db' AND TABLE_NAME='advertisements' AND COLUMN_NAME='campaign_name')=0, 'ALTER TABLE advertisements ADD COLUMN campaign_name VARCHAR(255) AFTER title', 'SELECT 1')); PREPARE stmt FROM @sql_ad1; EXECUTE stmt; DEALLOCATE PREPARE stmt;
SET @sql_ad2 = (SELECT IF((SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA='tsosm_db' AND TABLE_NAME='advertisements' AND COLUMN_NAME='ad_type')=0, 'ALTER TABLE advertisements ADD COLUMN ad_type VARCHAR(50) NOT NULL DEFAULT ''SIDEBAR_BANNER'' AFTER campaign_name, ADD INDEX idx_ad_type (ad_type)', 'SELECT 1')); PREPARE stmt FROM @sql_ad2; EXECUTE stmt; DEALLOCATE PREPARE stmt;
SET @sql_ad3 = (SELECT IF((SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA='tsosm_db' AND TABLE_NAME='advertisements' AND COLUMN_NAME='headline')=0, 'ALTER TABLE advertisements ADD COLUMN headline VARCHAR(500) AFTER ad_type, ADD COLUMN subheadline VARCHAR(500) AFTER headline, ADD COLUMN description TEXT AFTER subheadline, ADD COLUMN cta_text VARCHAR(255) AFTER description', 'SELECT 1')); PREPARE stmt FROM @sql_ad3; EXECUTE stmt; DEALLOCATE PREPARE stmt;
SET @sql_ad4 = (SELECT IF((SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA='tsosm_db' AND TABLE_NAME='advertisements' AND COLUMN_NAME='placement')=0, 'ALTER TABLE advertisements ADD COLUMN placement VARCHAR(100) NOT NULL DEFAULT ''SIDEBAR'' AFTER position, ADD INDEX idx_placement (placement)', 'SELECT 1')); PREPARE stmt FROM @sql_ad4; EXECUTE stmt; DEALLOCATE PREPARE stmt;
SET @sql_ad5 = (SELECT IF((SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA='tsosm_db' AND TABLE_NAME='advertisements' AND COLUMN_NAME='status')=0, 'ALTER TABLE advertisements ADD COLUMN status VARCHAR(30) NOT NULL DEFAULT ''ACTIVE'' AFTER is_active, ADD INDEX idx_ad_status (status)', 'SELECT 1')); PREPARE stmt FROM @sql_ad5; EXECUTE stmt; DEALLOCATE PREPARE stmt;
SET @sql_ad6 = (SELECT IF((SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA='tsosm_db' AND TABLE_NAME='advertisements' AND COLUMN_NAME='sponsor_name')=0, 'ALTER TABLE advertisements ADD COLUMN sponsor_name VARCHAR(255) AFTER status, ADD COLUMN sponsor_logo VARCHAR(500) AFTER sponsor_name, ADD COLUMN sponsor_website VARCHAR(500) AFTER sponsor_logo, ADD COLUMN sponsor_notes TEXT AFTER sponsor_website', 'SELECT 1')); PREPARE stmt FROM @sql_ad6; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- 2. Campaign Analytics table (daily per-campaign metrics)
CREATE TABLE IF NOT EXISTS campaign_analytics (
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,
    advertisement_id BIGINT NOT NULL,
    date             DATE   NOT NULL,
    impressions      INT    NOT NULL DEFAULT 0,
    clicks           INT    NOT NULL DEFAULT 0,
    ctr              DECIMAL(5,2) GENERATED ALWAYS AS (CASE WHEN impressions > 0 THEN (clicks * 100.0 / impressions) ELSE 0 END) STORED,
    UNIQUE KEY uk_campaign_date (advertisement_id, date),
    INDEX idx_analytics_ad (advertisement_id),
    INDEX idx_analytics_date (date),
    FOREIGN KEY (advertisement_id) REFERENCES advertisements(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- 3. Migrate existing data: set defaults for new columns
UPDATE advertisements SET ad_type = 'SIDEBAR_BANNER' WHERE ad_type IS NULL OR ad_type = '';
UPDATE advertisements SET status = CASE WHEN is_active = 1 THEN 'ACTIVE' ELSE 'PAUSED' END WHERE status IS NULL OR status = '';
UPDATE advertisements SET placement = CONCAT('["', position, '"]') WHERE placement IS NULL OR placement = '';
