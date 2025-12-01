-- SUPAP Backend - Payments Module Update
-- Phase 6: Payments Integration - Add payment_method column if not exists

-- Add payment_method column if it doesn't exist (for existing installations)
DO $$
BEGIN
    IF NOT EXISTS (
        SELECT 1 FROM information_schema.columns 
        WHERE table_name = 'payments' AND column_name = 'payment_method'
    ) THEN
        ALTER TABLE payments ADD COLUMN payment_method VARCHAR(20) NOT NULL DEFAULT 'CASH';
    END IF;
END $$;

