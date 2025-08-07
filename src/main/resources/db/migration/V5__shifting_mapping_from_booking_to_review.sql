-- Drop FK only if it exists
ALTER TABLE booking
DROP FOREIGN KEY FK_BOOKING_ON_REVIEW;

-- Add column only if it doesn't already exist
ALTER TABLE booking_review
ADD booking_id BIGINT NULL;

-- Add foreign key constraint
ALTER TABLE booking_review
ADD CONSTRAINT FK_BOOKING_REVIEW_ON_BOOKING FOREIGN KEY (booking_id) REFERENCES booking (id);

-- Drop column only if it exists
ALTER TABLE booking
DROP COLUMN review_id;
