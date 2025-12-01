-- SUPAP Backend - Events Module
-- Phase 2: Events Module - Create events, speakers, and registrations tables

-- Events table
CREATE TABLE events (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    event_type VARCHAR(50) NOT NULL,
    event_date TIMESTAMP NOT NULL,
    event_time VARCHAR(50),
    location_type VARCHAR(20) NOT NULL,
    location VARCHAR(255),
    meeting_url VARCHAR(500),
    capacity INTEGER,
    registered_count INTEGER DEFAULT 0,
    pricing TEXT,
    price_member DECIMAL(10, 2) DEFAULT 0,
    price_non_member DECIMAL(10, 2),
    price_student DECIMAL(10, 2),
    price_international DECIMAL(10, 2),
    status VARCHAR(20) NOT NULL DEFAULT 'DRAFT',
    image_url VARCHAR(500),
    featured BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Event speakers table
CREATE TABLE event_speakers (
    id BIGSERIAL PRIMARY KEY,
    event_id BIGINT NOT NULL REFERENCES events(id) ON DELETE CASCADE,
    name VARCHAR(100) NOT NULL,
    title VARCHAR(50),
    bio TEXT,
    photo_url VARCHAR(500),
    display_order INTEGER DEFAULT 0
);

-- Event registrations table
CREATE TABLE event_registrations (
    id BIGSERIAL PRIMARY KEY,
    event_id BIGINT NOT NULL REFERENCES events(id) ON DELETE CASCADE,
    user_id BIGINT REFERENCES users(id) ON DELETE SET NULL,
    email VARCHAR(255) NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100),
    phone VARCHAR(20),
    registration_type VARCHAR(20) NOT NULL,
    amount_paid DECIMAL(10, 2),
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    confirmation_code VARCHAR(50) UNIQUE,
    registered_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Indexes for performance
CREATE INDEX idx_events_date ON events(event_date);
CREATE INDEX idx_events_status ON events(status);
CREATE INDEX idx_events_type ON events(event_type);
CREATE INDEX idx_events_featured ON events(featured);
CREATE INDEX idx_event_speakers_event ON event_speakers(event_id);
CREATE INDEX idx_registrations_event ON event_registrations(event_id);
CREATE INDEX idx_registrations_user ON event_registrations(user_id);
CREATE INDEX idx_registrations_status ON event_registrations(status);
CREATE INDEX idx_registrations_email ON event_registrations(email);
CREATE INDEX idx_registrations_confirmation ON event_registrations(confirmation_code);

