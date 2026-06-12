-- ============================================================
-- V5: Multilingual Support — languages, translations, story translations
-- ============================================================

-- 1. Languages reference table
CREATE TABLE IF NOT EXISTS languages (
    id          BIGINT       AUTO_INCREMENT PRIMARY KEY,
    code        VARCHAR(10)  NOT NULL,
    name        VARCHAR(50)  NOT NULL,
    native_name VARCHAR(100) NOT NULL,
    flag_emoji  VARCHAR(10),
    is_default  TINYINT(1)   NOT NULL DEFAULT 0,
    is_active   TINYINT(1)   NOT NULL DEFAULT 1,
    sort_order  INT          NOT NULL DEFAULT 0,
    created_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_lang_code (code),
    INDEX idx_lang_active (is_active)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 2. Translations table (admin-managed key-value pairs for dynamic UI content)
CREATE TABLE IF NOT EXISTS translations (
    id           BIGINT       AUTO_INCREMENT PRIMARY KEY,
    locale       VARCHAR(10)  NOT NULL,
    group_key    VARCHAR(100) NOT NULL,
    message_key  VARCHAR(255) NOT NULL,
    value        MEDIUMTEXT   NOT NULL,
    created_at   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY uk_translation (locale, group_key, message_key),
    INDEX idx_translations_group (group_key),
    INDEX idx_translations_locale (locale)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 3. Story translations
CREATE TABLE IF NOT EXISTS story_translations (
    id                 BIGINT       AUTO_INCREMENT PRIMARY KEY,
    story_id           BIGINT       NOT NULL,
    locale             VARCHAR(10)  NOT NULL,
    title              VARCHAR(500) NOT NULL,
    slug               VARCHAR(500) NOT NULL,
    content            LONGTEXT     NOT NULL,
    excerpt            TEXT,
    is_auto_translated TINYINT(1)   NOT NULL DEFAULT 0,
    translated_by      BIGINT,
    created_at         DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at         DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY uk_story_translation (story_id, locale),
    INDEX idx_story_translations_locale (locale),
    INDEX idx_story_translations_slug (slug),
    FULLTEXT INDEX ft_story_translations_search (title, content, excerpt),
    FOREIGN KEY (story_id) REFERENCES stories(id) ON DELETE CASCADE,
    FOREIGN KEY (locale) REFERENCES languages(code) ON DELETE CASCADE,
    FOREIGN KEY (translated_by) REFERENCES users(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 4. Email template translations
CREATE TABLE IF NOT EXISTS email_template_translations (
    id          BIGINT       AUTO_INCREMENT PRIMARY KEY,
    template_id BIGINT       NOT NULL,
    locale      VARCHAR(10)  NOT NULL,
    subject     VARCHAR(500) NOT NULL,
    body        TEXT         NOT NULL,
    created_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY uk_email_tpl_translation (template_id, locale),
    FOREIGN KEY (template_id) REFERENCES email_templates(id) ON DELETE CASCADE,
    FOREIGN KEY (locale) REFERENCES languages(code) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================
-- ALTER existing tables (idempotent via INFORMATION_SCHEMA)
-- ============================================================

-- 5. Add original_language to stories
SET @sql_story_lang = (SELECT IF(
    (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
     WHERE TABLE_SCHEMA = 'tsosm_db' AND TABLE_NAME = 'stories' AND COLUMN_NAME = 'original_language') = 0,
    'ALTER TABLE stories ADD COLUMN original_language VARCHAR(10) NOT NULL DEFAULT ''en'' AFTER pinned_to_homepage',
    'SELECT 1'
));
PREPARE stmt FROM @sql_story_lang; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- 6. Add original_language to submissions
SET @sql_sub_lang = (SELECT IF(
    (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
     WHERE TABLE_SCHEMA = 'tsosm_db' AND TABLE_NAME = 'submissions' AND COLUMN_NAME = 'original_language') = 0,
    'ALTER TABLE submissions ADD COLUMN original_language VARCHAR(10) NOT NULL DEFAULT ''en'' AFTER publish_preference',
    'SELECT 1'
));
PREPARE stmt FROM @sql_sub_lang; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- 7. Add preferred_language to users
SET @sql_user_lang = (SELECT IF(
    (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
     WHERE TABLE_SCHEMA = 'tsosm_db' AND TABLE_NAME = 'users' AND COLUMN_NAME = 'preferred_language') = 0,
    'ALTER TABLE users ADD COLUMN preferred_language VARCHAR(10) DEFAULT NULL AFTER email_verified_at',
    'SELECT 1'
));
PREPARE stmt FROM @sql_user_lang; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- ============================================================
-- Seed languages
-- ============================================================

INSERT INTO languages (code, name, native_name, flag_emoji, is_default, is_active, sort_order) VALUES
('en', 'English',    'English',      '🇬🇧', 1, 1, 1),
('fr', 'French',     'Français',     '🇫🇷', 0, 1, 2),
('rw', 'Kinyarwanda','Ikinyarwanda', '🇷🇼', 0, 1, 3),
('sw', 'Kiswahili',  'Kiswahili',    '🇹🇿', 0, 1, 4)
ON DUPLICATE KEY UPDATE name = VALUES(name);
