-- =============================================================================
-- SSM — Story Workflow Enhancement Migration (Idempotent)
-- Flyway Migration: V2__story_workflow_enhancements.sql
-- =============================================================================

-- 1. Add story_id to submissions (only if missing)
SET @sql1 = (SELECT IF(
    (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
     WHERE TABLE_SCHEMA = 'tsosm_db' AND TABLE_NAME = 'submissions' AND COLUMN_NAME = 'story_id') = 0,
    'ALTER TABLE submissions ADD COLUMN story_id VARCHAR(20) UNIQUE AFTER id, ADD INDEX idx_submissions_story_id (story_id)',
    'SELECT 1'));
PREPARE stmt FROM @sql1; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- 2. Add story_id to stories (only if missing)
SET @sql2 = (SELECT IF(
    (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
     WHERE TABLE_SCHEMA = 'tsosm_db' AND TABLE_NAME = 'stories' AND COLUMN_NAME = 'story_id') = 0,
    'ALTER TABLE stories ADD COLUMN story_id VARCHAR(20) UNIQUE AFTER id, ADD INDEX idx_stories_story_id (story_id)',
    'SELECT 1'));
PREPARE stmt FROM @sql2; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- 3. Add pinned_to_homepage to stories (only if missing)
SET @sql3 = (SELECT IF(
    (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
     WHERE TABLE_SCHEMA = 'tsosm_db' AND TABLE_NAME = 'stories' AND COLUMN_NAME = 'pinned_to_homepage') = 0,
    'ALTER TABLE stories ADD COLUMN pinned_to_homepage TINYINT(1) NOT NULL DEFAULT 0 AFTER is_success_story, ADD INDEX idx_stories_pinned (pinned_to_homepage)',
    'SELECT 1'));
PREPARE stmt FROM @sql3; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- 4. Add reviewer_notes to stories (only if missing)
SET @sql4 = (SELECT IF(
    (SELECT COUNT(*) FROM INFORMATION_SCHEMA.COLUMNS
     WHERE TABLE_SCHEMA = 'tsosm_db' AND TABLE_NAME = 'stories' AND COLUMN_NAME = 'reviewer_notes') = 0,
    'ALTER TABLE stories ADD COLUMN reviewer_notes TEXT AFTER pinned_to_homepage',
    'SELECT 1'));
PREPARE stmt FROM @sql4; EXECUTE stmt; DEALLOCATE PREPARE stmt;

-- 5. Story Notifications table
CREATE TABLE IF NOT EXISTS story_notifications (
    id              BIGINT       AUTO_INCREMENT PRIMARY KEY,
    recipient_email VARCHAR(255) NOT NULL,
    recipient_name  VARCHAR(150),
    story_id        VARCHAR(20)  NOT NULL,
    story_title     VARCHAR(500),
    notification_type VARCHAR(50) NOT NULL,
    subject         VARCHAR(500),
    message         TEXT         NOT NULL,
    email_sent      TINYINT(1)   NOT NULL DEFAULT 0,
    is_read         TINYINT(1)   NOT NULL DEFAULT 0,
    read_at         DATETIME,
    created_at      DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_notif_recipient (recipient_email),
    INDEX idx_notif_story_id  (story_id),
    INDEX idx_notif_type      (notification_type),
    INDEX idx_notif_is_read   (is_read),
    INDEX idx_notif_created   (created_at)
) ENGINE=InnoDB;

-- 6. Email Templates table
CREATE TABLE IF NOT EXISTS email_templates (
    id           BIGINT       AUTO_INCREMENT PRIMARY KEY,
    template_key VARCHAR(50)  NOT NULL UNIQUE,
    name         VARCHAR(100) NOT NULL,
    subject      VARCHAR(500) NOT NULL,
    body         TEXT         NOT NULL,
    description  VARCHAR(255),
    updated_by   BIGINT,
    updated_at   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    created_at   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_templates_key (template_key),
    FOREIGN KEY fk_tpl_updater (updated_by) REFERENCES users(id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- 7. Seed email templates (skip if already present)
INSERT IGNORE INTO email_templates (template_key, name, subject, body, description) VALUES
('APPROVAL', 'Story Approval Notification',
 'Your Story Has Been Approved! - SSM Stories',
 '<!DOCTYPE html><html><head><style>body{font-family:Arial,sans-serif;line-height:1.6;color:#333;max-width:600px;margin:0 auto;padding:20px}.header{background:linear-gradient(135deg,#1E3A8A,#1E40AF);color:#fff;padding:30px;border-radius:12px 12px 0 0;text-align:center}.header h1{margin:0;font-size:24px}.content{background:#f9fafb;padding:30px;border:1px solid #e5e7eb}.story-id{display:inline-block;background:#1E3A8A;color:#fff;padding:6px 16px;border-radius:20px;font-size:14px;margin:12px 0}.footer{background:#1E3A8A;color:#fff;padding:20px 30px;border-radius:0 0 12px 12px;text-align:center;font-size:12px}</style></head><body><div class="header"><h1>Story Approved!</h1></div><div class="content"><p>Dear <strong>{authorName}</strong>,</p><p>Great news! Your story <strong>"{storyTitle}"</strong> has been reviewed and approved.</p><div class="story-id">Story ID: {storyId}</div><p>Your story is now in the publishing queue. We will notify you when it goes live on the SSM platform.</p><p>With gratitude,<br><strong>The SSM Editorial Team</strong></p></div><div class="footer"><p>(c) 2026 The Struggles of Single Mothers.</p></div></body></html>',
 'Sent when an admin approves a story submission'),

('REJECTION', 'Story Rejection Notification',
 'Update on Your Story Submission - SSM Stories',
 '<!DOCTYPE html><html><head><style>body{font-family:Arial,sans-serif;line-height:1.6;color:#333;max-width:600px;margin:0 auto;padding:20px}.header{background:linear-gradient(135deg,#DC2626,#B91C1C);color:#fff;padding:30px;border-radius:12px 12px 0 0;text-align:center}.content{background:#f9fafb;padding:30px;border:1px solid #e5e7eb}.story-id{display:inline-block;background:#DC2626;color:#fff;padding:6px 16px;border-radius:20px;font-size:14px;margin:12px 0}.notes{background:#FEF2F2;border-left:4px solid #DC2626;padding:16px;margin:16px 0;border-radius:4px}.footer{background:#DC2626;color:#fff;padding:20px 30px;border-radius:0 0 12px 12px;text-align:center;font-size:12px}</style></head><body><div class="header"><h1>Submission Update</h1></div><div class="content"><p>Dear <strong>{authorName}</strong>,</p><p>After careful review, we regret that your story <strong>"{storyTitle}"</strong> could not be accepted at this time.</p><div class="story-id">Story ID: {storyId}</div><div class="notes"><strong>Reviewer Notes:</strong><br>{reviewerNotes}</div><p>Please revise and resubmit. We are here to help.</p><p>With respect,<br><strong>The SSM Editorial Team</strong></p></div><div class="footer"><p>(c) 2026 SSM.</p></div></body></html>',
 'Sent when an admin rejects a story submission'),

('REVISION_REQUEST', 'Story Revision Request',
 'Changes Requested for Your Story - SSM Stories',
 '<!DOCTYPE html><html><head><style>body{font-family:Arial,sans-serif;line-height:1.6;color:#333;max-width:600px;margin:0 auto;padding:20px}.header{background:linear-gradient(135deg,#F59E0B,#D97706);color:#1E3A8A;padding:30px;border-radius:12px 12px 0 0;text-align:center}.content{background:#f9fafb;padding:30px;border:1px solid #e5e7eb}.story-id{display:inline-block;background:#F59E0B;color:#1E3A8A;padding:6px 16px;border-radius:20px;font-size:14px;margin:12px 0}.notes{background:#FFFBEB;border-left:4px solid #F59E0B;padding:16px;margin:16px 0;border-radius:4px}.footer{background:#F59E0B;color:#1E3A8A;padding:20px 30px;border-radius:0 0 12px 12px;text-align:center;font-size:12px}</style></head><body><div class="header"><h1>Revision Requested</h1></div><div class="content"><p>Dear <strong>{authorName}</strong>,</p><p>Your story <strong>"{storyTitle}"</strong> has great potential but needs a few revisions.</p><div class="story-id">Story ID: {storyId}</div><div class="notes"><strong>Requested Changes:</strong><br>{reviewerNotes}</div><p>Please update and resubmit. We look forward to your revised story!</p><p>Warmly,<br><strong>The SSM Editorial Team</strong></p></div><div class="footer"><p>(c) 2026 SSM.</p></div></body></html>',
 'Sent when an admin requests changes to a submission'),

('PUBLICATION', 'Story Publication Notification',
 'Your Story Is Now Live! - SSM Stories',
 '<!DOCTYPE html><html><head><style>body{font-family:Arial,sans-serif;line-height:1.6;color:#333;max-width:600px;margin:0 auto;padding:20px}.header{background:linear-gradient(135deg,#059669,#047857);color:#fff;padding:30px;border-radius:12px 12px 0 0;text-align:center}.content{background:#f9fafb;padding:30px;border:1px solid #e5e7eb}.story-id{display:inline-block;background:#059669;color:#fff;padding:6px 16px;border-radius:20px;font-size:14px;margin:12px 0}.cta-button{display:inline-block;background:#F59E0B;color:#1E3A8A;padding:14px 32px;border-radius:12px;text-decoration:none;font-weight:bold;margin:20px 0;font-size:16px}.footer{background:#059669;color:#fff;padding:20px 30px;border-radius:0 0 12px 12px;text-align:center;font-size:12px}</style></head><body><div class="header"><h1>Your Story Is Live!</h1></div><div class="content"><p>Dear <strong>{authorName}</strong>,</p><p>Congratulations! Your story <strong>"{storyTitle}"</strong> is now published and live on the SSM platform!</p><div class="story-id">Story ID: {storyId}</div><a href="{storyUrl}" class="cta-button">Read Your Published Story</a><p>Thank you for sharing your journey with the world!</p><p>With gratitude,<br><strong>The SSM Editorial Team</strong></p></div><div class="footer"><p>(c) 2026 SSM.</p></div></body></html>',
 'Sent when an admin publishes an approved story');

-- 8. Data migration: update old status values to new
UPDATE stories SET status = 'PENDING_REVIEW' WHERE status = 'DRAFT';

UPDATE submissions SET status = 'PENDING_REVIEW' WHERE status = 'PENDING';
UPDATE submissions SET status = 'PENDING_REVIEW' WHERE status = 'APPROVED' AND reviewed_by IS NULL;

-- Update column defaults to match new enum
ALTER TABLE stories MODIFY COLUMN status VARCHAR(50) NOT NULL DEFAULT 'PENDING_REVIEW';
ALTER TABLE submissions MODIFY COLUMN status VARCHAR(50) NOT NULL DEFAULT 'PENDING_REVIEW';
