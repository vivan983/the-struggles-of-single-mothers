-- =============================================================================
-- SSM — Contact Center & Version History Upgrade
-- Flyway Migration: V3__contact_version_upgrade.sql
-- =============================================================================

-- 1. Add status and reply fields to contact_messages
SET @sql_cm1 = (SELECT IF(
    (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
     WHERE TABLE_SCHEMA = 'tsosm_db' AND TABLE_NAME = 'contact_messages' AND COLUMN_NAME = 'status') = 0,
    'ALTER TABLE contact_messages ADD COLUMN status VARCHAR(20) NOT NULL DEFAULT ''OPEN'' AFTER message, ADD INDEX idx_contact_status (status)',
    'SELECT 1'));
PREPARE stmt FROM @sql_cm1; EXECUTE stmt; DEALLOCATE PREPARE stmt;

SET @sql_cm2 = (SELECT IF(
    (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
     WHERE TABLE_SCHEMA = 'tsosm_db' AND TABLE_NAME = 'contact_messages' AND COLUMN_NAME = 'reply_text') = 0,
    'ALTER TABLE contact_messages ADD COLUMN reply_text TEXT AFTER status',
    'SELECT 1'));
PREPARE stmt FROM @sql_cm2; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- 2. Message Replies table (threaded conversation support)
CREATE TABLE IF NOT EXISTS message_replies (
    id           BIGINT   AUTO_INCREMENT PRIMARY KEY,
    message_id   BIGINT   NOT NULL,
    reply_text   TEXT     NOT NULL,
    replied_by   BIGINT,
    replied_at   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_at   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_replies_message (message_id),
    FOREIGN KEY (message_id) REFERENCES contact_messages(id) ON DELETE CASCADE,
    FOREIGN KEY (replied_by) REFERENCES users(id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- 3. Story Versions table (edit history snapshots)
CREATE TABLE IF NOT EXISTS story_versions (
    id             BIGINT   AUTO_INCREMENT PRIMARY KEY,
    story_id       BIGINT   NOT NULL,
    version_number INT      NOT NULL,
    title          VARCHAR(500) NOT NULL,
    content        LONGTEXT NOT NULL,
    excerpt        TEXT,
    modified_by    BIGINT,
    modified_at    DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_versions_story (story_id),
    INDEX idx_versions_number (story_id, version_number),
    FOREIGN KEY (story_id) REFERENCES stories(id) ON DELETE CASCADE,
    FOREIGN KEY (modified_by) REFERENCES users(id) ON DELETE SET NULL
) ENGINE=InnoDB;
