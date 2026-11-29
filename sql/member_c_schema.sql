-- LostLink Member C schema migration (MySQL 8+)
-- Run after the existing users and items tables have been created.
ALTER TABLE items ADD COLUMN item_color VARCHAR(80) NULL;

CREATE TABLE IF NOT EXISTS matches (
  match_id INT AUTO_INCREMENT PRIMARY KEY,
  lost_item_id INT NOT NULL,
  found_item_id INT NOT NULL,
  match_score TINYINT UNSIGNED NOT NULL,
  match_status VARCHAR(20) NOT NULL DEFAULT 'SUGGESTED',
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  CONSTRAINT uq_match_pair UNIQUE (lost_item_id, found_item_id),
  CONSTRAINT fk_match_lost FOREIGN KEY (lost_item_id) REFERENCES items(item_id),
  CONSTRAINT fk_match_found FOREIGN KEY (found_item_id) REFERENCES items(item_id),
  CONSTRAINT chk_match_score CHECK (match_score BETWEEN 0 AND 100)
);

CREATE TABLE IF NOT EXISTS item_verification (
  lost_item_id INT PRIMARY KEY,
  secret_salt VARBINARY(32) NOT NULL,
  secret_hash VARBINARY(64) NOT NULL,
  failed_attempts INT NOT NULL DEFAULT 0,
  locked_until TIMESTAMP NULL,
  CONSTRAINT fk_verification_item FOREIGN KEY (lost_item_id) REFERENCES items(item_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS recovery_requests (
  request_id INT AUTO_INCREMENT PRIMARY KEY,
  lost_item_id INT NOT NULL,
  found_item_id INT NOT NULL,
  requester_user_id INT NOT NULL,
  status ENUM('PENDING','VERIFIED','REJECTED','COMPLETED','CANCELLED') NOT NULL DEFAULT 'PENDING',
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  CONSTRAINT fk_request_lost FOREIGN KEY (lost_item_id) REFERENCES items(item_id),
  CONSTRAINT fk_request_found FOREIGN KEY (found_item_id) REFERENCES items(item_id),
  CONSTRAINT fk_request_user FOREIGN KEY (requester_user_id) REFERENCES users(user_id)
);
