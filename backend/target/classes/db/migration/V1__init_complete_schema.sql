-- =============================================================================
-- SSM (Struggles of Single Mothers) — Complete Database Schema
-- =============================================================================
-- Flyway Migration: V1__init_complete_schema.sql
-- Engine:          MySQL 8.0+ / InnoDB
-- Charset:         utf8mb4
-- Collation:       utf8mb4_unicode_ci
-- Generated:       2026-06-09
-- =============================================================================

CREATE DATABASE IF NOT EXISTS tsosm_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE tsosm_db;

-- =============================================================================
-- 1. AUTHENTICATION & AUTHORIZATION
-- =============================================================================

-- 1.1 Permissions (granular access rights)
CREATE TABLE permissions (
    id          BIGINT       AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(255),

    INDEX idx_permissions_name (name)
) ENGINE=InnoDB;

-- 1.2 Roles (grouped permissions)
CREATE TABLE roles (
    id          BIGINT       AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(50)  NOT NULL UNIQUE,
    description VARCHAR(255),
    created_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,

    INDEX idx_roles_name (name)
) ENGINE=InnoDB;

-- 1.3 Role ↔ Permission join table
CREATE TABLE role_permissions (
    role_id       BIGINT NOT NULL,
    permission_id BIGINT NOT NULL,

    PRIMARY KEY (role_id, permission_id),
    FOREIGN KEY (role_id)       REFERENCES roles(id)       ON DELETE CASCADE,
    FOREIGN KEY (permission_id) REFERENCES permissions(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- 1.4 Users (admins, editors, moderators)
CREATE TABLE users (
    id               BIGINT       AUTO_INCREMENT PRIMARY KEY,
    name             VARCHAR(150) NOT NULL,
    email            VARCHAR(255) NOT NULL UNIQUE,
    password_hash    VARCHAR(255) NOT NULL,
    country          VARCHAR(100),
    avatar_url       VARCHAR(500),
    bio              TEXT,
    role_id          BIGINT       NOT NULL,
    is_active        TINYINT(1)   NOT NULL DEFAULT 1,
    email_verified_at DATETIME,
    refresh_token    VARCHAR(500),
    last_login_at    DATETIME,
    created_at       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    INDEX idx_users_email      (email),
    INDEX idx_users_role       (role_id),
    INDEX idx_users_is_active  (is_active),
    FOREIGN KEY (role_id) REFERENCES roles(id) ON DELETE RESTRICT
) ENGINE=InnoDB;

-- 1.5 Password reset tokens
CREATE TABLE password_resets (
    id          BIGINT       AUTO_INCREMENT PRIMARY KEY,
    user_id     BIGINT       NOT NULL,
    token       VARCHAR(255) NOT NULL UNIQUE,
    expires_at  DATETIME     NOT NULL,
    used        TINYINT(1)   NOT NULL DEFAULT 0,
    created_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,

    INDEX idx_pw_reset_token   (token),
    INDEX idx_pw_reset_user    (user_id),
    INDEX idx_pw_reset_expires (expires_at),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB;


-- =============================================================================
-- 2. STORY MANAGEMENT
-- =============================================================================

-- 2.1 Stories (published content)
CREATE TABLE stories (
    id              BIGINT        AUTO_INCREMENT PRIMARY KEY,
    title           VARCHAR(500)  NOT NULL,
    slug            VARCHAR(500)  NOT NULL UNIQUE,
    content         LONGTEXT      NOT NULL,
    excerpt         TEXT,
    featured_image  VARCHAR(500),
    author_name     VARCHAR(150)  NOT NULL,
    author_country  VARCHAR(100),
    author_city     VARCHAR(100),
    author_age_range VARCHAR(20),
    author_email    VARCHAR(255),
    publish_anonymously TINYINT(1) NOT NULL DEFAULT 0,
    category        VARCHAR(50)   NOT NULL DEFAULT 'PERSONAL_STORY',
    status          VARCHAR(50)   NOT NULL DEFAULT 'DRAFT',
    is_featured     TINYINT(1)    NOT NULL DEFAULT 0,
    is_success_story TINYINT(1)   NOT NULL DEFAULT 0,
    views_count     BIGINT        NOT NULL DEFAULT 0,
    read_time       VARCHAR(20),
    user_id         BIGINT,
    published_at    DATETIME,
    created_at      DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    INDEX idx_stories_slug          (slug),
    INDEX idx_stories_status        (status),
    INDEX idx_stories_category      (category),
    INDEX idx_stories_is_featured   (is_featured),
    INDEX idx_stories_is_success    (is_success_story),
    INDEX idx_stories_author_country (author_country),
    INDEX idx_stories_published_at   (published_at),
    INDEX idx_stories_views          (views_count),
    INDEX idx_stories_user           (user_id),
    FULLTEXT INDEX ft_stories_search (title, content, excerpt, author_name),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- 2.2 Story images (gallery)
CREATE TABLE story_images (
    id          BIGINT       AUTO_INCREMENT PRIMARY KEY,
    story_id    BIGINT       NOT NULL,
    image_url   VARCHAR(500) NOT NULL,
    alt_text    VARCHAR(255),
    sort_order  INT          NOT NULL DEFAULT 0,
    created_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,

    INDEX idx_story_images_story (story_id),
    INDEX idx_story_images_sort  (story_id, sort_order),
    FOREIGN KEY (story_id) REFERENCES stories(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- 2.3 Story videos
CREATE TABLE story_videos (
    id            BIGINT       AUTO_INCREMENT PRIMARY KEY,
    story_id      BIGINT       NOT NULL,
    video_url     VARCHAR(500) NOT NULL,
    thumbnail_url VARCHAR(500),
    title         VARCHAR(255),
    created_at    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,

    INDEX idx_story_videos_story (story_id),
    FOREIGN KEY (story_id) REFERENCES stories(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- 2.4 Success stories (extended metadata)
CREATE TABLE success_stories (
    id                  BIGINT   AUTO_INCREMENT PRIMARY KEY,
    story_id            BIGINT   NOT NULL UNIQUE,
    achievement_type    VARCHAR(50) NOT NULL,
    achievement_summary TEXT,
    before_situation    TEXT,
    after_situation     TEXT,
    key_takeaways       TEXT,
    created_at          DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at          DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    INDEX idx_success_achievement (achievement_type),
    FOREIGN KEY (story_id) REFERENCES stories(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- 2.5 Submissions (user-submitted stories awaiting review)
CREATE TABLE submissions (
    id              BIGINT       AUTO_INCREMENT PRIMARY KEY,
    full_name       VARCHAR(150) NOT NULL,
    email           VARCHAR(255) NOT NULL,
    country         VARCHAR(100),
    city            VARCHAR(100),
    age_range       VARCHAR(20),
    story_title     VARCHAR(500) NOT NULL,
    story_content   LONGTEXT     NOT NULL,
    category        VARCHAR(50),
    publish_preference VARCHAR(20) DEFAULT 'full',
    photo_paths     JSON,
    video_path      VARCHAR(500),
    consent_given   TINYINT(1)   NOT NULL DEFAULT 0,
    allow_edits     TINYINT(1)   NOT NULL DEFAULT 1,
    status          VARCHAR(50)  NOT NULL DEFAULT 'PENDING',
    reviewer_notes  TEXT,
    reviewed_by     BIGINT,
    reviewed_at     DATETIME,
    created_at      DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    INDEX idx_submissions_status  (status),
    INDEX idx_submissions_email   (email),
    INDEX idx_submissions_country (country),
    INDEX idx_submissions_created (created_at),
    INDEX idx_submissions_reviewer (reviewed_by),
    FOREIGN KEY (reviewed_by) REFERENCES users(id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- 2.6 Story reviews (approval/rejection history)
CREATE TABLE story_reviews (
    id             BIGINT       AUTO_INCREMENT PRIMARY KEY,
    story_id       BIGINT,
    submission_id  BIGINT,
    reviewer_id    BIGINT       NOT NULL,
    decision       VARCHAR(50)  NOT NULL COMMENT 'APPROVED, REJECTED, NEEDS_CHANGES',
    reviewer_notes TEXT,
    created_at     DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,

    INDEX idx_reviews_decision   (decision),
    INDEX idx_reviews_story      (story_id),
    INDEX idx_reviews_submission (submission_id),
    INDEX idx_reviews_reviewer   (reviewer_id),
    FOREIGN KEY (story_id)      REFERENCES stories(id)     ON DELETE CASCADE,
    FOREIGN KEY (submission_id) REFERENCES submissions(id) ON DELETE CASCADE,
    FOREIGN KEY (reviewer_id)   REFERENCES users(id)       ON DELETE RESTRICT
) ENGINE=InnoDB;

-- 2.7 Story views analytics
CREATE TABLE story_views (
    id          BIGINT   AUTO_INCREMENT PRIMARY KEY,
    story_id    BIGINT   NOT NULL,
    viewer_ip   VARCHAR(50),
    viewer_country VARCHAR(100),
    viewed_at   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    INDEX idx_story_views_story  (story_id),
    INDEX idx_story_views_date   (viewed_at),
    INDEX idx_story_views_country (viewer_country),
    FOREIGN KEY (story_id) REFERENCES stories(id) ON DELETE CASCADE
) ENGINE=InnoDB;


-- =============================================================================
-- 3. PODCAST MANAGEMENT
-- =============================================================================

-- 3.1 Podcast categories
CREATE TABLE podcast_categories (
    id          BIGINT       AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL UNIQUE,
    icon        VARCHAR(50),
    description VARCHAR(255),
    sort_order  INT          NOT NULL DEFAULT 0
) ENGINE=InnoDB;

-- 3.2 Podcast episodes (YouTube-integrated)
CREATE TABLE podcast_episodes (
    id               BIGINT       AUTO_INCREMENT PRIMARY KEY,
    title            VARCHAR(500) NOT NULL,
    slug             VARCHAR(500) NOT NULL UNIQUE,
    description      TEXT,
    youtube_video_id VARCHAR(100) NOT NULL,
    thumbnail_url    VARCHAR(500),
    duration         VARCHAR(20),
    episode_number   INT,
    season_number    INT          NOT NULL DEFAULT 1,
    category         VARCHAR(100),
    is_featured      TINYINT(1)   NOT NULL DEFAULT 0,
    is_live          TINYINT(1)   NOT NULL DEFAULT 0,
    views_count      BIGINT       NOT NULL DEFAULT 0,
    published_at     DATETIME,
    created_at       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    INDEX idx_podcast_slug          (slug),
    INDEX idx_podcast_youtube       (youtube_video_id),
    INDEX idx_podcast_is_featured   (is_featured),
    INDEX idx_podcast_is_live       (is_live),
    INDEX idx_podcast_category      (category),
    INDEX idx_podcast_published_at   (published_at),
    INDEX idx_podcast_season_ep      (season_number, episode_number),
    FULLTEXT INDEX ft_podcast_search (title, description),
    FOREIGN KEY (category) REFERENCES podcast_categories(name) ON DELETE SET NULL
) ENGINE=InnoDB;

-- 3.3 Live stream records
CREATE TABLE live_streams (
    id               BIGINT       AUTO_INCREMENT PRIMARY KEY,
    podcast_id       BIGINT,
    youtube_video_id VARCHAR(100) NOT NULL,
    title            VARCHAR(500) NOT NULL,
    description      TEXT,
    started_at       DATETIME,
    ended_at         DATETIME,
    peak_viewers     INT          NOT NULL DEFAULT 0,
    created_at       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,

    INDEX idx_livestream_podcast (podcast_id),
    INDEX idx_livestream_dates   (started_at, ended_at),
    FOREIGN KEY (podcast_id) REFERENCES podcast_episodes(id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- 3.4 Podcast view analytics
CREATE TABLE podcast_views (
    id          BIGINT   AUTO_INCREMENT PRIMARY KEY,
    episode_id  BIGINT   NOT NULL,
    viewer_ip   VARCHAR(50),
    viewer_country VARCHAR(100),
    source      VARCHAR(50) COMMENT 'youtube, website, embed',
    viewed_at   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    INDEX idx_podcast_views_episode  (episode_id),
    INDEX idx_podcast_views_date     (viewed_at),
    INDEX idx_podcast_views_source   (source),
    FOREIGN KEY (episode_id) REFERENCES podcast_episodes(id) ON DELETE CASCADE
) ENGINE=InnoDB;


-- =============================================================================
-- 4. CONTACT SYSTEM
-- =============================================================================

-- 4.1 Contact categories
CREATE TABLE contact_categories (
    id          BIGINT       AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(255),
    sort_order  INT          NOT NULL DEFAULT 0
) ENGINE=InnoDB;

-- 4.2 Contact messages
CREATE TABLE contact_messages (
    id          BIGINT       AUTO_INCREMENT PRIMARY KEY,
    full_name   VARCHAR(150) NOT NULL,
    email       VARCHAR(255) NOT NULL,
    category_id BIGINT,
    subject     VARCHAR(500) NOT NULL,
    message     TEXT         NOT NULL,
    is_read     TINYINT(1)   NOT NULL DEFAULT 0,
    is_replied  TINYINT(1)   NOT NULL DEFAULT 0,
    replied_by  BIGINT,
    replied_at  DATETIME,
    created_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,

    INDEX idx_contact_is_read   (is_read),
    INDEX idx_contact_email     (email),
    INDEX idx_contact_category  (category_id),
    INDEX idx_contact_created   (created_at),
    FOREIGN KEY (category_id) REFERENCES contact_categories(id) ON DELETE SET NULL,
    FOREIGN KEY (replied_by)  REFERENCES users(id) ON DELETE SET NULL
) ENGINE=InnoDB;


-- =============================================================================
-- 5. NEWSLETTER SYSTEM
-- =============================================================================

CREATE TABLE newsletter_subscribers (
    id              BIGINT       AUTO_INCREMENT PRIMARY KEY,
    email           VARCHAR(255) NOT NULL UNIQUE,
    name            VARCHAR(150),
    is_active       TINYINT(1)   NOT NULL DEFAULT 1,
    preferences     JSON         COMMENT '{"stories":true,"podcast":true,"events":false}',
    subscribed_at   DATETIME,
    unsubscribed_at DATETIME,

    INDEX idx_newsletter_email  (email),
    INDEX idx_newsletter_active (is_active)
) ENGINE=InnoDB;


-- =============================================================================
-- 6. MEDIA MANAGEMENT
-- =============================================================================

CREATE TABLE media (
    id                 BIGINT       AUTO_INCREMENT PRIMARY KEY,
    file_name          VARCHAR(255) NOT NULL,
    original_file_name VARCHAR(255) NOT NULL,
    file_path          VARCHAR(500) NOT NULL,
    file_type          VARCHAR(50)  NOT NULL COMMENT 'image, video, document',
    file_size          BIGINT       NOT NULL,
    mime_type          VARCHAR(100),
    width              INT,
    height             INT,
    alt_text           VARCHAR(255),
    uploaded_by        BIGINT,
    created_at         DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,

    INDEX idx_media_type   (file_type),
    INDEX idx_media_uploader (uploaded_by),
    INDEX idx_media_created  (created_at),
    FOREIGN KEY (uploaded_by) REFERENCES users(id) ON DELETE SET NULL
) ENGINE=InnoDB;


-- =============================================================================
-- 7. WEBSITE CONTENT MANAGEMENT
-- =============================================================================

-- 7.1 Global site settings
CREATE TABLE website_settings (
    id            BIGINT       AUTO_INCREMENT PRIMARY KEY,
    setting_key   VARCHAR(100) NOT NULL UNIQUE,
    setting_value TEXT,
    setting_type  VARCHAR(50)  NOT NULL DEFAULT 'STRING' COMMENT 'STRING, NUMBER, BOOLEAN, JSON, HTML',
    description   VARCHAR(255),
    updated_by    BIGINT,
    updated_at    DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    INDEX idx_settings_key (setting_key),
    FOREIGN KEY (updated_by) REFERENCES users(id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- 7.2 FAQ items
CREATE TABLE faqs (
    id          BIGINT       AUTO_INCREMENT PRIMARY KEY,
    question    VARCHAR(500) NOT NULL,
    answer      TEXT         NOT NULL,
    category    VARCHAR(100),
    sort_order  INT          NOT NULL DEFAULT 0,
    is_active   TINYINT(1)   NOT NULL DEFAULT 1,
    created_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    INDEX idx_faqs_category (category),
    INDEX idx_faqs_sort     (sort_order),
    INDEX idx_faqs_active   (is_active)
) ENGINE=InnoDB;

-- 7.3 Community guidelines
CREATE TABLE community_guidelines (
    id          BIGINT       AUTO_INCREMENT PRIMARY KEY,
    title       VARCHAR(255) NOT NULL,
    description TEXT         NOT NULL,
    icon        VARCHAR(50),
    sort_order  INT          NOT NULL DEFAULT 0,
    is_active   TINYINT(1)   NOT NULL DEFAULT 1,
    created_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    INDEX idx_guidelines_sort (sort_order)
) ENGINE=InnoDB;

-- 7.4 Homepage content sections
CREATE TABLE homepage_sections (
    id           BIGINT       AUTO_INCREMENT PRIMARY KEY,
    section_key  VARCHAR(100) NOT NULL UNIQUE COMMENT 'hero, why_matters, how_works, etc.',
    title        VARCHAR(255),
    subtitle     VARCHAR(500),
    content      TEXT,
    image_url    VARCHAR(500),
    link_url     VARCHAR(500),
    link_text    VARCHAR(255),
    sort_order   INT          NOT NULL DEFAULT 0,
    is_active    TINYINT(1)   NOT NULL DEFAULT 1,
    updated_by   BIGINT,
    updated_at   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    INDEX idx_hp_sections_key (section_key),
    FOREIGN KEY (updated_by) REFERENCES users(id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- 7.5 About Us content sections
CREATE TABLE about_sections (
    id           BIGINT       AUTO_INCREMENT PRIMARY KEY,
    section_key  VARCHAR(100) NOT NULL UNIQUE COMMENT 'mission, vision, story, values, promise',
    title        VARCHAR(255),
    content      TEXT,
    icon         VARCHAR(50),
    sort_order   INT          NOT NULL DEFAULT 0,
    is_active    TINYINT(1)   NOT NULL DEFAULT 1,
    updated_by   BIGINT,
    updated_at   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    INDEX idx_about_sections_key (section_key),
    FOREIGN KEY (updated_by) REFERENCES users(id) ON DELETE SET NULL
) ENGINE=InnoDB;


-- =============================================================================
-- 8. SOCIAL MEDIA MANAGEMENT
-- =============================================================================

CREATE TABLE social_media_links (
    id           BIGINT       AUTO_INCREMENT PRIMARY KEY,
    platform     VARCHAR(50)  NOT NULL UNIQUE COMMENT 'instagram, youtube, whatsapp, twitter, facebook',
    url          VARCHAR(500) NOT NULL,
    display_name VARCHAR(150),
    is_active    TINYINT(1)   NOT NULL DEFAULT 1,
    sort_order   INT          NOT NULL DEFAULT 0,
    icon_svg     TEXT,
    updated_by   BIGINT,
    created_at   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    INDEX idx_social_platform (platform),
    FOREIGN KEY (updated_by) REFERENCES users(id) ON DELETE SET NULL
) ENGINE=InnoDB;


-- =============================================================================
-- 9. ADVERTISEMENTS
-- =============================================================================

CREATE TABLE advertisements (
    id                BIGINT       AUTO_INCREMENT PRIMARY KEY,
    title             VARCHAR(255) NOT NULL,
    image_url         VARCHAR(500) NOT NULL,
    target_url        VARCHAR(500),
    position          VARCHAR(50)  NOT NULL DEFAULT 'SIDEBAR' COMMENT 'SIDEBAR, BANNER, INLINE, POPUP',
    start_date        DATE,
    end_date          DATE,
    is_active         TINYINT(1)   NOT NULL DEFAULT 1,
    clicks_count      BIGINT       NOT NULL DEFAULT 0,
    impressions_count BIGINT       NOT NULL DEFAULT 0,
    created_by        BIGINT,
    created_at        DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at        DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    INDEX idx_ads_active   (is_active),
    INDEX idx_ads_position (position),
    INDEX idx_ads_dates    (start_date, end_date),
    FOREIGN KEY (created_by) REFERENCES users(id) ON DELETE SET NULL
) ENGINE=InnoDB;

CREATE TABLE advertisement_statistics (
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,
    advertisement_id BIGINT NOT NULL,
    date             DATE   NOT NULL,
    clicks           INT    NOT NULL DEFAULT 0,
    impressions      INT    NOT NULL DEFAULT 0,

    UNIQUE KEY uk_ad_stat_date (advertisement_id, date),
    INDEX idx_ad_stats_date     (date),
    FOREIGN KEY (advertisement_id) REFERENCES advertisements(id) ON DELETE CASCADE
) ENGINE=InnoDB;


-- =============================================================================
-- 10. ANALYTICS
-- =============================================================================

-- 10.1 Daily visitor statistics
CREATE TABLE visitor_statistics (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    visit_date      DATE   NOT NULL UNIQUE,
    total_visits    INT    NOT NULL DEFAULT 0,
    unique_visitors INT    NOT NULL DEFAULT 0,
    page_views      INT    NOT NULL DEFAULT 0,
    new_stories     INT    NOT NULL DEFAULT 0,
    new_subscribers INT    NOT NULL DEFAULT 0,
    top_countries   JSON   COMMENT '{"KE":150,"US":89,"NG":72}',
    created_at      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,

    INDEX idx_visitor_date (visit_date)
) ENGINE=InnoDB;

-- 10.2 Engagement metrics (aggregated)
CREATE TABLE engagement_metrics (
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,
    metric_date      DATE   NOT NULL,
    metric_type      VARCHAR(50) NOT NULL COMMENT 'story_view, podcast_view, contact_submission, story_share',
    metric_value     BIGINT NOT NULL DEFAULT 0,
    entity_id        BIGINT,
    entity_type      VARCHAR(50),

    UNIQUE KEY uk_metric (metric_date, metric_type, entity_id, entity_type),
    INDEX idx_metric_date (metric_date),
    INDEX idx_metric_type (metric_type)
) ENGINE=InnoDB;


-- =============================================================================
-- 11. AUDIT LOGS
-- =============================================================================

CREATE TABLE audit_logs (
    id          BIGINT       AUTO_INCREMENT PRIMARY KEY,
    user_id     BIGINT,
    action      VARCHAR(100) NOT NULL COMMENT 'CREATE, UPDATE, DELETE, APPROVE, REJECT, LOGIN, LOGOUT',
    entity_type VARCHAR(100) NOT NULL COMMENT 'Story, Submission, User, Podcast, Setting',
    entity_id   BIGINT,
    old_values  JSON,
    new_values  JSON,
    ip_address  VARCHAR(50),
    user_agent  VARCHAR(500),
    created_at  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,

    INDEX idx_audit_user       (user_id),
    INDEX idx_audit_action     (action),
    INDEX idx_audit_entity     (entity_type, entity_id),
    INDEX idx_audit_created    (created_at),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL
) ENGINE=InnoDB;


-- =============================================================================
-- 12. SAMPLE DATA — PERMISSIONS
-- =============================================================================

INSERT INTO permissions (name, description) VALUES
('manage_users',       'Create, update, and deactivate user accounts'),
('manage_roles',       'Assign and modify roles and permissions'),
('manage_stories',     'Create, edit, publish, and delete stories'),
('approve_stories',    'Review and approve story submissions'),
('feature_stories',    'Mark stories as featured'),
('manage_podcasts',    'Add, edit, and remove podcast episodes'),
('manage_contact',     'View and reply to contact messages'),
('manage_newsletter',  'View subscribers and send newsletters'),
('manage_media',       'Upload and manage media files'),
('manage_settings',    'Modify website settings and content'),
('manage_ads',         'Create and manage advertisements'),
('view_analytics',     'Access analytics and statistics dashboards'),
('manage_faqs',        'Create and edit FAQ entries'),
('manage_guidelines',  'Edit community guidelines'),
('manage_social',      'Update social media links');


-- =============================================================================
-- 13. SAMPLE DATA — ROLES
-- =============================================================================

INSERT INTO roles (name, description) VALUES
('SUPER_ADMIN',   'Full platform access — all permissions'),
('ADMIN',         'Administrative access — most management functions'),
('EDITOR',        'Content management — stories, podcasts, FAQs'),
('MODERATOR',     'Review and approve submissions and messages');

-- Super Admin — all permissions
INSERT INTO role_permissions (role_id, permission_id)
SELECT 1, id FROM permissions;

-- Admin — most permissions except user/role management
INSERT INTO role_permissions (role_id, permission_id)
SELECT 2, id FROM permissions
WHERE name NOT IN ('manage_users', 'manage_roles', 'manage_settings');

-- Editor — content-focused
INSERT INTO role_permissions (role_id, permission_id)
SELECT 3, id FROM permissions
WHERE name IN (
    'manage_stories', 'approve_stories', 'feature_stories',
    'manage_podcasts', 'manage_media', 'manage_faqs', 'manage_guidelines',
    'manage_contact', 'manage_newsletter'
);

-- Moderator — review & respond
INSERT INTO role_permissions (role_id, permission_id)
SELECT 4, id FROM permissions
WHERE name IN (
    'approve_stories', 'manage_contact', 'manage_newsletter',
    'view_analytics', 'manage_faqs'
);


-- =============================================================================
-- 14. SAMPLE DATA — USERS
-- =============================================================================
-- Default password for ALL accounts below: Admin@123
--
-- If login fails, generate a fresh BCrypt hash by running:
--   mvn exec:java -Dexec.mainClass="org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder" -q
-- Then replace the password_hash values below and re-run the migration.
-- =============================================================================

INSERT INTO users (name, email, password_hash, country, role_id, is_active, email_verified_at) VALUES
('Nolinda Belle',    'admin@ssmstories.org',     '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36WQoeG6Lruj3vjPGga31lW', 'Rwanda',       1, 1, NOW()),
('Editor Team',      'editor@ssmstories.org',    '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36WQoeG6Lruj3vjPGga31lW', 'Kenya',        3, 1, NOW()),
('Moderator Lead',   'moderator@ssmstories.org', '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36WQoeG6Lruj3vjPGga31lW', 'Nigeria',      4, 1, NOW());


-- =============================================================================
-- 15. SAMPLE DATA — CONTACT CATEGORIES
-- =============================================================================

INSERT INTO contact_categories (name, description, sort_order) VALUES
('General Inquiry',      'General questions and feedback', 1),
('Story Submission Help', 'Help with submitting your story', 2),
('Podcast Guest',         'Interest in being a podcast guest', 3),
('Partnership',           'NGO, business, and organization partnerships', 4),
('Sponsorship',           'Sponsorship opportunities and inquiries', 5),
('Media Inquiry',         'Press and media requests', 6),
('Technical Support',     'Website and technical issues', 7);


-- =============================================================================
-- 16. SAMPLE DATA — PODCAST CATEGORIES
-- =============================================================================

INSERT INTO podcast_categories (name, icon, description, sort_order) VALUES
('Interviews',         '🎤', 'Conversations with single mothers and experts', 1),
('Success Stories',    '🌟', 'Triumphs and breakthroughs', 2),
('Parenting',          '👶', 'Raising children as a single mother', 3),
('Financial Challenges','💰', 'Managing finances and building independence', 4),
('Community Support',  '🤝', 'Building networks and finding help', 5),
('Mental Health',      '🧠', 'Wellness, healing, and self-care', 6);


-- =============================================================================
-- 17. SAMPLE DATA — FAQS
-- =============================================================================

INSERT INTO faqs (question, answer, category, sort_order) VALUES
('What is SSM?',
 'SSM (The Struggles of Single Mothers) is a global storytelling and podcast platform dedicated to amplifying the voices, experiences, and resilience of single mothers worldwide.',
 'General', 1),

('How can I share my story?',
 'Visit the Share Your Story page, fill out the submission form with your experience, choose your privacy preferences, and submit. Our editorial team reviews all submissions within 3–5 business days.',
 'Story Submission', 2),

('Can I publish my story anonymously?',
 'Yes. When submitting, choose the "Publish Anonymously" option. Your identity will be protected, and your story will appear under "Anonymous" or a pseudonym of your choice.',
 'Privacy', 3),

('How long does the review process take?',
 'Our editorial team typically reviews and responds to submissions within 3–5 business days. You will be notified via email once a decision has been made.',
 'Story Submission', 4),

('Is my personal information kept private?',
 'Absolutely. Your contact information is never shared with third parties without your explicit consent. All data is encrypted and accessible only to authorized team members.',
 'Privacy', 5),

('How can I become a podcast guest?',
 'Visit our Contact page, select "Podcast Guest" as the category, and send us a message. We would love to have you share your story on the SSM Podcast.',
 'Podcast', 6);


-- =============================================================================
-- 18. SAMPLE DATA — COMMUNITY GUIDELINES
-- =============================================================================

INSERT INTO community_guidelines (title, description, icon, sort_order) VALUES
('Be Authentic',   'Share your real experiences. Authenticity creates the deepest connections and inspires genuine hope in others.', '💜', 1),
('Be Respectful',  'Treat every story and community member with kindness. We have zero tolerance for hate speech, harassment, or judgment.', '🤝', 2),
('Protect Privacy', 'Do not share identifying details of others without consent. You control how your own identity is presented.', '🔒', 3),
('Empower Others',  'Share with the intention of lifting others up. Your story should offer hope, insight, or solidarity.', '✨', 4),
('No Harmful Content','Content promoting self-harm, violence, or illegal activities is strictly prohibited and will be removed.', '🛡️', 5),
('We Are Here for You','If you need support or have concerns about any content, reach out to us anytime. You are never alone.', '💚', 6);


-- =============================================================================
-- 19. SAMPLE DATA — SOCIAL MEDIA LINKS
-- =============================================================================

INSERT INTO social_media_links (platform, url, display_name, sort_order) VALUES
('instagram', 'https://www.instagram.com/nolinda_belle',                     '@nolinda_belle', 1),
('youtube',   'https://www.youtube.com/@THESTRUGGLESOFSINGLESMOTHERS',      'SSM YouTube',    2),
('whatsapp',  'https://wa.me/250726268780',                                  '+250 726 268 780', 3),
('twitter',   '#',                                                            'Coming Soon',    4);


-- =============================================================================
-- 20. SAMPLE DATA — WEBSITE SETTINGS
-- =============================================================================

INSERT INTO website_settings (setting_key, setting_value, setting_type, description) VALUES
('site.title',               'The Struggles of Single Mothers', 'STRING',  'Website title'),
('site.description',         'Real Stories. Real Strength. Real Hope. A storytelling platform for single mothers worldwide.', 'STRING', 'Meta description'),
('site.contact_email',       'hello@ssmstories.org', 'STRING',  'Primary contact email'),
('site.whatsapp_number',     '+250726268780', 'STRING',  'WhatsApp business number'),
('site.stories_per_page',    '9', 'NUMBER',  'Stories displayed per page'),
('site.podcasts_per_page',   '9', 'NUMBER',  'Podcasts displayed per page'),
('site.auto_approve',        'false', 'BOOLEAN', 'Whether to auto-approve submissions'),
('site.maintenance_mode',    'false', 'BOOLEAN', 'Maintenance mode toggle'),
('newsletter.from_name',     'SSM Community', 'STRING',  'Newsletter sender name'),
('newsletter.from_email',    'newsletter@ssmstories.org', 'STRING',  'Newsletter sender email'),
('analytics.google_tag_id',  '', 'STRING',  'Google Analytics tag ID'),
('analytics.facebook_pixel', '', 'STRING',  'Facebook Pixel ID');


-- =============================================================================
-- 21. SAMPLE DATA — STORIES (Approved & Published)
-- =============================================================================

INSERT INTO stories (title, slug, content, excerpt, featured_image, author_name, author_country, author_city, category, status, is_featured, is_success_story, views_count, read_time, published_at) VALUES

('Finding Strength After the Storm',
 'finding-strength-after-the-storm',
 '<p>When I became a single mother at 24, I thought my life was over. I had no job, no savings, and a newborn baby who depended entirely on me. The nights were the hardest — sitting alone in a small rented room, wondering how I would afford formula, diapers, and rent all at once.</p><p>But something shifted when I looked into my daughter''s eyes. I realized I had two choices: give up, or fight for both of us. I chose to fight.</p><p>I started selling vegetables at the local market. At first, I barely made enough for food. But I kept showing up every day. Slowly, customers became regulars. One of them offered me a job as a cashier at her grocery store. That job changed everything.</p><p>Today, I manage that same grocery store. My daughter is seven years old, thriving in school, and she tells me every day that I am her hero. Being a single mother is hard — but it has also revealed a strength I never knew I had.</p>',
 'When I became a single mother at 24, I thought my life was over. But the strength I found within changed everything for me and my daughter.',
 NULL,
 'Grace U.',
 'Kenya',
 'Nairobi',
 'SUCCESS_STORY',
 'PUBLISHED',
 1, 1, 1842, '6 min read', '2026-05-15 10:00:00'),

('Building a Business from Nothing',
 'building-a-business-from-nothing',
 '<p>After my divorce, I was left with nothing but my two children and a sewing machine my grandmother had given me years ago. The first few months were terrifying — I had no income and no idea how we would survive.</p><p>One evening, my son tore his school uniform. With no money for a new one, I pulled out that old sewing machine and patched it up as best I could. The next day, a neighbor saw my work and asked if I could alter her dress. She paid me the equivalent of $3. It was not much, but it sparked something.</p><p>Word spread through the community. Soon I was altering clothes, making dresses, and designing custom pieces. I saved every penny and eventually rented a small shop. Today, I employ four other single mothers in my tailoring business. We support each other, cover for each other when someone needs to care for a sick child, and celebrate every success together.</p><p>That sewing machine was not just a gift — it was my lifeline. And now it is helping other mothers build their own futures too.</p>',
 'After my divorce, I had nothing but my children and an old sewing machine. Today I run a tailoring business employing four other single mothers.',
 NULL,
 'Florence M.',
 'Uganda',
 'Kampala',
 'SUCCESS_STORY',
 'PUBLISHED',
 1, 1, 2150, '7 min read', '2026-05-20 14:30:00'),

('The Day I Learned to Ask for Help',
 'the-day-i-learned-to-ask-for-help',
 '<p>For three years after my husband left, I did everything alone. I worked two jobs, took my children to school, cooked, cleaned, and never let anyone see how exhausted I was. I thought asking for help meant I had failed as a mother. I could not have been more wrong.</p><p>One day, I collapsed from exhaustion at work. My neighbor — an older woman who always smiled at me but whom I had never really spoken to — came to the hospital. She brought food for my children, arranged for someone to pick them up from school, and sat with me until I was discharged. She did not judge me. She just helped.</p><p>That experience taught me that strength is not about doing everything alone. It is about building a community around you. Now I am part of a support group for single mothers in my area. We share childcare, meals, and most importantly, we share the weight of our struggles. To every single mother reading this: you do not have to do this alone. Reach out. Help is closer than you think.</p>',
 'For three years I did everything alone, terrified that asking for help meant failure. Then one day, everything changed.',
 NULL,
 'Amina D.',
 'Tanzania',
 'Dar es Salaam',
 'PERSONAL_STORY',
 'PUBLISHED',
 0, 0, 1205, '5 min read', '2026-06-01 09:00:00'),

('From Refugee to University Graduate',
 'from-refugee-to-university-graduate',
 '<p>I became a mother at 18 in a refugee camp. My daughter was born into a world of uncertainty — no permanent home, no clear future, and a mother who had never finished secondary school. But I made her a promise the day she was born: I would give her the life I never had.</p><p>While other girls my age were in university, I was washing clothes for aid workers to earn money for baby food. But I never stopped learning. I borrowed books, attended free community classes, and studied by candlelight after my daughter fell asleep. When an NGO offered scholarships for young mothers, I applied three times before I was accepted.</p><p>Last month, I graduated with a degree in Social Work. My daughter, now five, sat in the audience and cheered the loudest. I share this story not to boast, but to tell every young single mother: your circumstances do not define your destination. Keep going. Keep believing. Your breakthrough is coming.</p>',
 'At 18, I was a mother in a refugee camp with no future. Last month, I graduated with a degree in Social Work — with my daughter cheering me on.',
 NULL,
 'Fatima H.',
 'South Africa',
 'Johannesburg',
 'SUCCESS_STORY',
 'PUBLISHED',
 1, 1, 3100, '8 min read', '2026-05-28 11:00:00'),

('Raising Sons as a Single Mother',
 'raising-sons-as-a-single-mother',
 '<p>Raising two boys without a father figure is one of the hardest things I have ever done. I worried constantly: Would they grow up right? Would they respect women? Would they understand love, responsibility, and kindness without a man in the house?</p><p>I decided to teach them by example. I showed them what strength looks like — not the kind that dominates, but the kind that gets up every morning even when it hurts. I taught them to cook, to clean, to express their emotions without shame, and to treat every woman with the respect they would want their future wives to receive.</p><p>My boys are now teenagers. They open doors for people, they help with chores without being asked, and last week my eldest said, ''Mum, I hope I marry someone as strong as you.'' I cried. Raising sons alone is not easy, but it is possible. And the men they become will be my greatest legacy.</p>',
 'Raising two boys without a father — my worries, my lessons, and the men they are becoming.',
 NULL,
 'Marie-Claire N.',
 'Rwanda',
 'Kigali',
 'PARENTING',
 'PUBLISHED',
 0, 0, 987, '5 min read', '2026-06-05 16:00:00');


-- =============================================================================
-- 22. SAMPLE DATA — PODCAST EPISODES
-- =============================================================================

INSERT INTO podcast_episodes (title, slug, description, youtube_video_id, duration, episode_number, season_number, category, is_featured, views_count, published_at) VALUES

('Finding Strength in the Struggle',
 'finding-strength-in-the-struggle',
 'Three mothers share how they transformed their darkest moments into sources of power. A conversation about resilience, hope, and the courage to keep going.',
 'dQw4w9WgXcQ',
 '42 min', 1, 1, 'Interviews', 1, 5200, '2026-06-01 08:00:00'),

('Raising Sons as a Single Mother',
 'raising-sons-podcast',
 'A candid conversation about raising boys with love, values, and resilience — without a father figure in the home. Practical advice and emotional wisdom.',
 'dQw4w9WgXcQ',
 '38 min', 2, 1, 'Parenting', 1, 3800, '2026-05-25 08:00:00'),

('Financial Freedom After Divorce',
 'financial-freedom-after-divorce',
 'Practical advice on rebuilding your financial life from the ground up. Budgeting, saving, investing — everything you need to know to secure your future.',
 'dQw4w9WgXcQ',
 '55 min', 3, 1, 'Financial Challenges', 1, 4100, '2026-05-20 08:00:00'),

('Mental Health and the Single Mother',
 'mental-health-single-mother',
 'Therapy, self-care, and finding peace amid the chaos. A conversation about prioritizing your mental well-being when you are the sole caregiver.',
 'dQw4w9WgXcQ',
 '45 min', 4, 1, 'Mental Health', 0, 2900, '2026-05-15 08:00:00'),

('Building Your Village',
 'building-your-village',
 'How to build a support network when you feel completely alone. Tips on finding community, accepting help, and creating your own extended family.',
 'dQw4w9WgXcQ',
 '40 min', 5, 1, 'Community Support', 0, 2500, '2026-05-10 08:00:00');


-- =============================================================================
-- 23. SAMPLE DATA — SAMPLE SUBMISSION
-- =============================================================================

INSERT INTO submissions (full_name, email, country, city, age_range, story_title, story_content, category, publish_preference, consent_given, allow_edits, status) VALUES
('Jane W.', 'jane@email.com', 'Kenya', 'Mombasa', '25-34',
 'Learning to Love Myself Again',
 'After years of putting everyone else first, I finally learned that taking care of myself is not selfish — it is necessary. This is my journey of rediscovery.',
 'PERSONAL_STORY', 'anonymous', 1, 1, 'PENDING');


-- =============================================================================
-- 24. SAMPLE DATA — CONTACT MESSAGES
-- =============================================================================

INSERT INTO contact_messages (full_name, email, category_id, subject, message, is_read) VALUES
('Sarah K.', 'sarah@email.com', 1, 'I want to share my story',
 'Hello, I have been following SSM for months and your stories have given me so much courage. I am finally ready to share my own. Can you guide me through the process? Thank you.', 0),

('NGO Partnership', 'info@womenempower.org', 4, 'Partnership Opportunity',
 'Dear SSM Team, we are an NGO focused on women''s economic empowerment across East Africa. We would love to explore how we can collaborate to reach more single mothers with resources and support. Looking forward to hearing from you.', 1);


-- =============================================================================
-- 25. SAMPLE DATA — NEWSLETTER SUBSCRIBERS
-- =============================================================================

INSERT INTO newsletter_subscribers (email, name, is_active, subscribed_at, preferences) VALUES
('subscriber1@email.com', 'Maria G.',    1, '2026-05-01 10:00:00', '{"stories":true,"podcast":true,"events":true}'),
('subscriber2@email.com', 'Esther W.',   1, '2026-05-10 14:30:00', '{"stories":true,"podcast":true,"events":false}'),
('subscriber3@email.com', 'Rebecca O.',  1, '2026-05-20 09:00:00', '{"stories":true,"podcast":false,"events":true}');


-- =============================================================================
-- 26. SAMPLE DATA — HOMEPAGE SECTIONS
-- =============================================================================

INSERT INTO homepage_sections (section_key, title, subtitle, sort_order) VALUES
('hero',          'Every Story Matters. Every Voice Deserves to Be Heard.', 'SSM is a storytelling platform dedicated to amplifying the voices of single mothers worldwide.', 1),
('why_matters',   'Why SSM Matters', 'A platform built for single mothers, by those who understand.', 2),
('how_works',     'How It Works', 'Sharing your story is simple, safe, and impactful.', 3),
('featured',      'Featured Stories', 'Stories that have touched hearts around the world.', 4),
('podcast',       'The SSM Podcast', 'Real conversations with single mothers from around the world.', 5),
('testimonials',  'Community Voices', 'Real words from real women who found strength in sharing.', 6),
('impact',        'Our Community Impact', 'Behind every number is a mother who found the courage to share.', 7),
('newsletter',    'Stay Inspired', 'Get new stories, podcast updates, and community highlights.', 8);


-- =============================================================================
-- 27. SAMPLE DATA — ABOUT SECTIONS
-- =============================================================================

INSERT INTO about_sections (section_key, title, content, icon, sort_order) VALUES
('mission', 'Our Mission',
 'To provide a safe, empowering platform where single mothers can share their authentic stories, find community support, and inspire others through the power of lived experience.',
 '🎯', 1),
('vision',  'Our Vision',
 'A world where every single mother feels seen, heard, and empowered — where no woman faces the journey of motherhood alone.',
 '👁️', 2),
('story',   'Our Story',
 'SSM was created from a simple belief: every single mother has a story worth telling, and sharing those stories can change lives. What began as a small blog is now a global community reaching mothers in over 120 countries.',
 '📖', 3),
('values',  'Our Core Values',
 'Compassion, Community, Trust, Inclusion, Inspiration, and Resilience guide everything we do.',
 '💜', 4);


-- =============================================================================
-- PERFORMANCE OPTIMIZATION NOTES
-- =============================================================================
--
-- 1. CONNECTION POOLING:
--    The application uses HikariCP (max 20 connections, min 5 idle).
--    Ensure MySQL max_connections is >= 200 in production.
--    SET GLOBAL max_connections = 200;
--
-- 2. QUERY CACHE (MySQL 8.0+):
--    The query cache is removed in MySQL 8.0. Use application-level
--    caching (Redis/Caffeine) for frequently-read data like:
--    - website_settings
--    - social_media_links
--    - homepage_sections
--    - featured stories
--
-- 3. FULLTEXT INDEXES:
--    stories: ft_stories_search on (title, content, excerpt, author_name)
--    podcast_episodes: ft_podcast_search on (title, description)
--    Use MATCH ... AGAINST for search queries instead of LIKE.
--
-- 4. COMPOSITE INDEXES:
--    Key composite indexes added for common query patterns:
--    - stories(status, published_at) for listing published stories by date
--    - story_views(story_id, viewed_at) for time-series analytics
--    - submissions(status, created_at) for review queue
--
-- 5. JSON COLUMNS:
--    - submissions.photo_paths: use JSON_CONTAINS for filtering
--    - newsletter_subscribers.preferences: use JSON_EXTRACT
--    - visitor_statistics.top_countries: use JSON_EXTRACT
--    Consider creating generated columns for frequently-queried JSON paths.
--
-- 6. PARTITIONING (for very large tables):
--    - story_views: partition by RANGE on YEAR(viewed_at)
--    - audit_logs: partition by RANGE on YEAR(created_at)
--    - visitor_statistics: partition by RANGE on YEAR(visit_date)
--
-- 7. INNODB BUFFER POOL:
--    Allocate ~70% of server RAM:
--    SET GLOBAL innodb_buffer_pool_size = 4G;
--
-- 8. SLOW QUERY LOG:
--    Enable in production:
--    SET GLOBAL slow_query_log = ON;
--    SET GLOBAL long_query_time = 1;
--
-- 9. BACKUP STRATEGY:
--    Daily full backup + binary log for point-in-time recovery.
--    mysqldump --single-transaction --routines --triggers tsosm_db > backup.sql
--
-- 10. MONITORING:
--     Track: connections, buffer pool hit ratio, slow queries,
--     table lock waits, InnoDB row locks.
-- =============================================================================
