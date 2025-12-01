-- SUPAP Backend - Seed Initial Roles
-- Phase 1: Core Backend - Initial role data

INSERT INTO roles (name, description) VALUES
    ('ROLE_USER', 'Basic user access - can view public content and register for events'),
    ('ROLE_MEMBER', 'SUPAP member - free event access and member pricing'),
    ('ROLE_STUDENT', 'Student role - can enroll in courses and submit assignments'),
    ('ROLE_INSTRUCTOR', 'Instructor role - can manage own courses and grade assignments'),
    ('ROLE_ADMIN', 'Administrator - full access to manage all content'),
    ('ROLE_SUPER_ADMIN', 'Super Administrator - system-level access')
ON CONFLICT (name) DO NOTHING;

