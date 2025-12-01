-- SUPAP Backend - Content Management Module
-- Phase 3: Content Management - Create services, team, organization, newsletter, and contact tables

-- Services table
CREATE TABLE services (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    icon_name VARCHAR(100),
    display_order INTEGER DEFAULT 0,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Service details table (ElementCollection)
CREATE TABLE service_details (
    service_id BIGINT NOT NULL REFERENCES services(id) ON DELETE CASCADE,
    detail VARCHAR(255),
    PRIMARY KEY (service_id, detail)
);

-- Team commissions table
CREATE TABLE team_commissions (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    icon_name VARCHAR(100),
    color_gradient VARCHAR(100),
    icon_color VARCHAR(50),
    display_order INTEGER DEFAULT 0,
    active BOOLEAN NOT NULL DEFAULT TRUE
);

-- Team members table
CREATE TABLE team_members (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    title VARCHAR(50),
    position VARCHAR(100),
    commission_id BIGINT REFERENCES team_commissions(id) ON DELETE SET NULL,
    role VARCHAR(20),
    bio TEXT,
    photo_url VARCHAR(500),
    email VARCHAR(255),
    linkedin VARCHAR(255),
    display_order INTEGER DEFAULT 0,
    active BOOLEAN NOT NULL DEFAULT TRUE
);

-- Milestones table
CREATE TABLE milestones (
    id BIGSERIAL PRIMARY KEY,
    year VARCHAR(10),
    title VARCHAR(255) NOT NULL,
    description TEXT,
    display_order INTEGER DEFAULT 0
);

-- Partnerships table
CREATE TABLE partnerships (
    id BIGSERIAL PRIMARY KEY,
    category VARCHAR(50) NOT NULL,
    organization_name VARCHAR(255) NOT NULL,
    logo_url VARCHAR(500),
    website_url VARCHAR(500),
    display_order INTEGER DEFAULT 0,
    active BOOLEAN NOT NULL DEFAULT TRUE
);

-- Newsletter subscriptions table
CREATE TABLE newsletter_subscriptions (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(255) UNIQUE NOT NULL,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    subscribed_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    unsubscribed_at TIMESTAMP,
    confirmation_token VARCHAR(100) UNIQUE,
    confirmed BOOLEAN NOT NULL DEFAULT FALSE
);

-- Contact messages table
CREATE TABLE contact_messages (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL,
    phone VARCHAR(20),
    subject VARCHAR(255),
    message TEXT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'NEW',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    responded_at TIMESTAMP,
    response_notes TEXT
);

-- Indexes for performance
CREATE INDEX idx_services_active ON services(active);
CREATE INDEX idx_services_order ON services(display_order);
CREATE INDEX idx_commissions_active ON team_commissions(active);
CREATE INDEX idx_commissions_order ON team_commissions(display_order);
CREATE INDEX idx_members_commission ON team_members(commission_id);
CREATE INDEX idx_members_active ON team_members(active);
CREATE INDEX idx_members_order ON team_members(display_order);
CREATE INDEX idx_milestones_order ON milestones(display_order);
CREATE INDEX idx_milestones_year ON milestones(year);
CREATE INDEX idx_partnerships_category ON partnerships(category);
CREATE INDEX idx_partnerships_active ON partnerships(active);
CREATE INDEX idx_partnerships_order ON partnerships(display_order);
CREATE INDEX idx_subscriptions_email ON newsletter_subscriptions(email);
CREATE INDEX idx_subscriptions_status ON newsletter_subscriptions(status);
CREATE INDEX idx_subscriptions_token ON newsletter_subscriptions(confirmation_token);
CREATE INDEX idx_messages_status ON contact_messages(status);
CREATE INDEX idx_messages_email ON contact_messages(email);
CREATE INDEX idx_messages_created ON contact_messages(created_at);

