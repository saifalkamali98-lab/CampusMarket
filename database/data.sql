-- Campus Market - data.sql (sample data for the demo)
-- Passwords:  admin = Admin@123   |   all students = Student@123
USE campus_market_db;

INSERT INTO users (user_id, username, email, password_hash, full_name, role) VALUES
(1, 'admin',     'admin@ajman.ac.ae',        '$2a$10$P/ou8SPDPtAELaWcRlJ1Hu564yJoaP9xk7RJRCuA7Sh8gmzrvhoe2',     'System Administrator', 'ADMIN'),
(2, 'hamed',     '202320360@ajmanuni.ac.ae', '$2a$10$V/2a9rfFHwKTled8pW/dNerJ8Flc1MuBR5BMubJ8wWP9ayBJzw3GG',     'Hamed Adel',           'STUDENT'),
(3, 'abdulaziz', '202310909@ajmanuni.ac.ae', '$2a$10$n2wP1B/HH3e3V0a9AbUBNuA9YKSvITxsif220O33LSfRc96LOBnb.', 'Abdulaziz Zakareya',   'STUDENT'),
(4, 'abdulla',   '202311836@ajmanuni.ac.ae', '$2a$10$AXGzCPfJ88sya5B61xhAtehwuVYdrAXp2hzAuVCpAoZPJoID1vTiC',   'Abdulla Saif',         'STUDENT'),
(5, 'saif',      '202311825@ajmanuni.ac.ae', '$2a$10$bY2y7LyeQH.uNYjhY1qyJu4gSMnpl0X8PTG1lTKbySHi1zqfFXb3G',      'Saif Abdullah',        'STUDENT');

INSERT INTO categories (category_id, category_name) VALUES
(1, 'Textbooks'),
(2, 'Lab Equipment'),
(3, 'Calculators & Electronics'),
(4, 'Lecture Notes');

INSERT INTO products (product_id, seller_id, category_id, title, description, price, item_condition, status) VALUES
(1, 2, 1, 'Java: How to Program, 11th Edition', 'Some highlighting, no missing pages.', 85.00, 'GOOD', 'AVAILABLE'),
(2, 4, 1, 'Calculus: Early Transcendentals', 'Hardcover, used for one semester.', 120.00, 'LIKE_NEW', 'AVAILABLE'),
(3, 5, 3, 'TI-84 Plus Graphing Calculator', 'Works perfectly, with cover.', 150.00, 'GOOD', 'AVAILABLE'),
(4, 3, 2, 'White Lab Coat - Size M', 'Worn for one chemistry lab only.', 35.00, 'LIKE_NEW', 'AVAILABLE'),
(5, 3, 1, 'Database System Concepts, 7th Edition', 'Cover slightly worn.', 110.00, 'GOOD', 'AVAILABLE'),
(6, 5, 4, 'INT322 Web Technologies Notes', 'Printed notes for the whole course.', 25.00, 'NEW', 'PENDING');

INSERT INTO purchase_requests (request_id, product_id, buyer_id, offered_price, request_status) VALUES
(1, 1, 5, 70.00, 'PENDING'),
(2, 5, 5, NULL,  'ACCEPTED'),
(3, 3, 4, 120.00, 'PENDING');

INSERT INTO meeting_arrangements (request_id, proposed_location, proposed_time, meeting_status) VALUES
(2, 'Main Library', '2026-12-01 11:00:00', 'PROPOSED');
