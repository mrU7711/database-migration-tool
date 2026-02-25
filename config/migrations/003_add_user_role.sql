-- Migration: 003_add_user_role
-- Description: Add role column to users
ALTER TABLE users ADD COLUMN role VARCHAR(50) DEFAULT 'user';
