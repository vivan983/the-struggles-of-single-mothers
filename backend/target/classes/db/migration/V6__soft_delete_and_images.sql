-- ============================================================
-- V6: Soft Delete System & Image Metadata Tracking
-- ============================================================

-- 1. Add soft delete columns to stories table
SET @sql1 = (SELECT IF(
    (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
     WHERE TABLE_SCHEMA = 'tsosm_db' AND TABLE_NAME = 'stories' AND COLUMN_NAME = 'deleted_at') = 0,
    'ALTER TABLE stories ADD COLUMN deleted_at DATETIME NULL AFTER updated_at, ADD COLUMN deleted_by BIGINT NULL AFTER deleted_at, ADD INDEX idx_stories_deleted (deleted_at)',
    'SELECT 1'));
PREPARE stmt FROM @sql1; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- 2. Add soft delete columns to submissions table
SET @sql2 = (SELECT IF(
    (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
     WHERE TABLE_SCHEMA = 'tsosm_db' AND TABLE_NAME = 'submissions' AND COLUMN_NAME = 'deleted_at') = 0,
    'ALTER TABLE submissions ADD COLUMN deleted_at DATETIME NULL AFTER updated_at, ADD COLUMN deleted_by BIGINT NULL AFTER deleted_at, ADD INDEX idx_submissions_deleted (deleted_at)',
    'SELECT 1'));
PREPARE stmt FROM @sql2; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- 3. Create image_info table for metadata tracking
CREATE TABLE IF NOT EXISTS image_info (
    id              BIGINT       AUTO_INCREMENT PRIMARY KEY,
    file_path       VARCHAR(500) NOT NULL,
    original_name   VARCHAR(500),
    file_size       BIGINT,
    width_px        INT,
    height_px       INT,
    content_type    VARCHAR(100),
    thumbnail_path  VARCHAR(500),
    uploaded_by     BIGINT,
    entity_type     VARCHAR(50),
    entity_id       BIGINT,
    created_at      DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_image_info_path (file_path),
    INDEX idx_image_info_entity (entity_type, entity_id),
    INDEX idx_image_info_uploaded (uploaded_by)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 4. Add featured_image column to submissions
SET @sql4 = (SELECT IF(
    (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
     WHERE TABLE_SCHEMA = 'tsosm_db' AND TABLE_NAME = 'submissions' AND COLUMN_NAME = 'featured_image') = 0,
    'ALTER TABLE submissions ADD COLUMN featured_image VARCHAR(500) NULL AFTER photo_paths',
    'SELECT 1'));
PREPARE stmt FROM @sql4; EXECUTE stmt; DEALLOCATE PREPARE stmt;
