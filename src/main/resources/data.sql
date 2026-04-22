-- ============================================================
-- Smart City Guide — Seed Data (Dehradun Region Only)
-- Coordinates verified from Google Maps / Wikipedia / Mapcarta
-- ============================================================

-- Roles
INSERT INTO roles (name)
SELECT * FROM (SELECT 'ROLE_ADMIN') AS tmp
WHERE NOT EXISTS (SELECT name FROM roles WHERE name = 'ROLE_ADMIN');

INSERT INTO roles (name)
SELECT * FROM (SELECT 'ROLE_USER') AS tmp
WHERE NOT EXISTS (SELECT name FROM roles WHERE name = 'ROLE_USER');

-- ============================================================
-- TOURIST PLACES (20) — All Dehradun Region
-- ============================================================
DELETE FROM tourist_places;

INSERT INTO tourist_places (name, slug, category, address, latitude, longitude, rating, description, image_url) VALUES
-- Nature
('Robber''s Cave (Gucchupani)', 'robbers-cave-gucchupani', 'Nature', 'Anarwala, Dehradun', 30.3754, 78.0598, 4.5, 'A natural cave formation with a river flowing through it. Visitors wade through knee-deep water inside the narrow gorge — a unique Dehradun experience.', NULL),
('Sahastradhara', 'sahastradhara', 'Nature', 'Sahastradhara Road, Dehradun', 30.3853, 78.1298, 4.4, 'Famous sulphur-rich water springs cascading from limestone stalactites. The name means "Thousand-fold Spring" and the site offers ropeway rides.', NULL),
('Malsi Deer Park', 'malsi-deer-park', 'Nature', 'Malsi, Mussoorie Road, Dehradun', 30.3881, 78.0836, 4.2, 'A mini zoological park at the foothills of the Shivalik range, housing deer, peacocks, rabbits and other animals amidst lush greenery.', NULL),
('Lacchiwala Nature Park', 'lacchiwala-nature-park', 'Nature', 'Doiwala, Dehradun', 30.2230, 78.0766, 4.3, 'A serene picnic spot with a man-made pool fed by a natural stream, surrounded by sal and teak forest. Perfect for family outings.', NULL),
('Asan Barrage (Dhalipur Lake)', 'asan-barrage-dhalipur-lake', 'Nature', 'Asan, Dehradun District', 30.4358, 77.6656, 4.6, 'A Ramsar wetland site and bird-watching paradise at the confluence of Asan and Yamuna rivers. Home to migratory birds in winter.', NULL),
('Tiger Falls', 'tiger-falls', 'Nature', 'Chakrata, Dehradun District', 30.7050, 77.8939, 4.5, 'One of the highest direct waterfalls in India at 312 feet, tucked away in the dense forests of Chakrata — a hidden gem of Uttarakhand.', NULL),
('Rajaji National Park', 'rajaji-national-park', 'Nature', 'Mohand Range, Dehradun', 30.0581, 78.1728, 4.7, 'A sprawling national park across the Shivalik range, home to elephants, tigers, leopards and king cobras. A must for wildlife enthusiasts.', NULL),
('George Everest''s House', 'george-everests-house', 'Nature', 'Park Estate, Mussoorie', 30.4592, 78.0241, 4.4, 'The ruined hilltop estate of Sir George Everest, former Surveyor General of India. Offers breathtaking 360 views of the Doon Valley and Himalayas.', NULL),

-- Religious
('Tapkeshwar Temple', 'tapkeshwar-temple', 'Religious', 'Garhi Cantt, Dehradun', 30.3573, 78.0167, 4.6, 'An ancient cave temple dedicated to Lord Shiva, where water droplets naturally fall on the Shivling from the cave ceiling — hence the name "Tapkeshwar".', NULL),
('Mindrolling Monastery', 'mindrolling-monastery', 'Religious', 'Clement Town, Dehradun', 30.2618, 77.9973, 4.8, 'One of the largest Buddhist monasteries in India, featuring a 185-foot Great Stupa, stunning Japanese-style gardens and intricate Tibetan murals.', NULL),
('Tapovan Temple', 'tapovan-temple', 'Religious', 'Tapovan Enclave, Dehradun', 30.3355, 78.0963, 4.3, 'A sacred hillock temple on the banks of the River Tons, believed to be where Guru Dronacharya practiced meditation and archery.', NULL),
('Prakasheshwar Mahadev Temple', 'prakasheshwar-mahadev-temple', 'Religious', 'Mussoorie Road, Dehradun', 30.3800, 78.0700, 4.2, 'A modern 11-storey temple dedicated to Lord Shiva, offering panoramic views of the city from its upper levels.', NULL),
('Chandrabani Temple (Gautam Kund)', 'chandrabani-temple-gautam-kund', 'Religious', 'Chandrabani, Dehradun', 30.2830, 77.9724, 4.1, 'An ancient temple with a sacred water tank believed to be where Sage Gautam''s daughter Anjani gave birth to Lord Hanuman.', NULL),

-- Shopping
('Paltan Bazaar', 'paltan-bazaar', 'Shopping', 'Paltan Bazaar, Dehradun', 30.3201, 78.0366, 4.0, 'The busiest and most iconic market in Dehradun, offering everything from local woolens and Basmati rice to electronics and street food.', NULL),
('Rajpur Road', 'rajpur-road', 'Shopping', 'Rajpur Road, Dehradun', 30.3450, 78.0550, 4.1, 'The commercial heart of Dehradun, lined with cafes, showrooms and restaurants. A scenic 8-km road connecting the city to Mussoorie.', NULL),
('Pacific Mall', 'pacific-mall', 'Shopping', 'Jakhan, Rajpur Road, Dehradun', 30.3661, 78.0703, 4.3, 'The largest shopping mall in Dehradun with international brands, a multiplex cinema, food court and gaming zone.', NULL),

-- Educational
('Forest Research Institute (FRI)', 'forest-research-institute-fri', 'Educational', 'New Forest, Dehradun', 30.3419, 78.0015, 4.8, 'A colonial-era research institute established in 1906 with Greco-Roman architecture. Houses six museums covering forestry, botany and timber.', NULL),

-- Hospital
('Doon Hospital', 'doon-hospital', 'Hospital', 'Rajpur Road, Dehradun', 30.3188, 78.0422, 3.8, 'The oldest and largest government hospital in Dehradun, providing comprehensive healthcare services to the Doon Valley since 1946.', NULL),

-- Historical
('Khalanga War Memorial', 'khalanga-war-memorial', 'Nature', 'Khalanga, Dehradun', 30.3426, 78.0983, 4.3, 'A memorial commemorating the Anglo-Gurkha war of 1814, built by the British to honor the brave Gurkha defenders led by Balbhadra Kunwar.', NULL);


-- ============================================================
-- INSTITUTES (20) — All Dehradun Region
-- ============================================================
DELETE FROM institutes;

INSERT INTO institutes (name, slug, type, address, latitude, longitude, website, rating, description, image_url) VALUES
-- Universities
('University of Petroleum & Energy Studies (UPES)', 'upes', 'UNIVERSITY', 'Energy Acres, Bidholi, Dehradun', 30.4172, 77.9682, 'https://upes.ac.in', 4.5, 'A leading private university specializing in energy, infrastructure, transportation and IT sectors. NAAC A-graded with strong industry placements.', NULL),
('Graphic Era Deemed University', 'graphic-era-university', 'UNIVERSITY', 'Bell Road, Clement Town, Dehradun', 30.2675, 77.9959, 'https://geu.ac.in', 4.3, 'NAAC A+ graded deemed university known for engineering, computer science and management programs. Strong placement record with top MNCs.', NULL),
('DIT University', 'dit-university', 'UNIVERSITY', 'Mussoorie Diversion Road, Dehradun', 30.3987, 78.0763, 'https://dituniversity.edu.in', 4.2, 'A well-established university offering UGC-approved programs in engineering, architecture, design and applied sciences.', NULL),
('Doon University', 'doon-university', 'UNIVERSITY', 'Kedarpur, Mothrowala Road, Dehradun', 30.2674, 78.0449, 'https://doonuniversity.ac.in', 4.1, 'Uttarakhand state university established in 2005, offering programs in arts, science, engineering and management.', NULL),
('Uttaranchal University', 'uttaranchal-university', 'UNIVERSITY', 'Prem Nagar, Arcadia Grant, Dehradun', 30.3399, 77.9509, 'https://uttaranchaluniversity.ac.in', 4.0, 'A multi-disciplinary university with 10+ schools covering law, engineering, management, pharmacy and applied sciences.', NULL),
('IMS Unison University', 'ims-unison-university', 'UNIVERSITY', 'Makkawala Greens, Mussoorie Diversion Road', 30.4001, 78.0781, 'https://iuu.ac', 4.0, 'A private university focusing on management, law, liberal arts, science and mass communication with an emphasis on industry integration.', NULL),
('ICFAI University Dehradun', 'icfai-university-dehradun', 'UNIVERSITY', 'Rajawala Road, Central Hope Town, Dehradun', 30.3362, 78.0532, 'https://iudehradun.edu.in', 3.9, 'Part of the prestigious ICFAI group, offering BBA, MBA, BCA, B.Tech and law programs with a focus on case-study pedagogy.', NULL),

-- Schools
('The Doon School', 'the-doon-school', 'SCHOOL', 'Mall Road, Dehradun', 30.3340, 78.0308, 'https://doonschool.com', 4.9, 'India''s most prestigious all-boys boarding school, founded in 1935. Alumni include heads of state, industrialists and Olympians.', NULL),
('Welham Boys'' School', 'welham-boys-school', 'SCHOOL', '5 Circular Road, Dehradun', 30.3168, 78.0460, 'https://welhamboys.org', 4.8, 'A premier residential school for boys founded in 1937, known for academic excellence, sports culture and distinguished alumni.', NULL),
('Welham Girls'' School', 'welham-girls-school', 'SCHOOL', '18 Municipal Road, Dehradun', 30.3175, 78.0490, 'https://welhamgirls.com', 4.8, 'One of India''s top girls boarding schools, established in 1957. Focused on empowering young women through holistic education.', NULL),
('Rashtriya Indian Military College (RIMC)', 'rimc', 'SCHOOL', 'Garhi Cantt, Dehradun', 30.3423, 78.0215, 'https://rimc.gov.in', 4.9, 'An elite military feeder institution established in 1922, preparing cadets for entry into the National Defence Academy.', NULL),
('St. Joseph''s Academy', 'st-josephs-academy', 'SCHOOL', 'Rajpur Road, Dehradun', 30.3295, 78.0487, 'https://sjadehradun.com', 4.4, 'A renowned ICSE/ISC school run by the Patrician Brothers, known for strong academics, sports achievements and discipline.', NULL),

-- Colleges
('Indian Military Academy (IMA)', 'indian-military-academy-ima', 'COLLEGE', 'IMA Prem Nagar, Dehradun', 30.3320, 77.9809, 'https://indianarmy.nic.in', 4.9, 'The premier training academy for officers of the Indian Army, established in 1932. The famous Chetwode Building is its hallmark.', NULL),
('Wadia Institute of Himalayan Geology', 'wadia-institute', 'COLLEGE', '33 GMS Road, Dehradun', 30.3283, 78.0131, 'https://wihg.res.in', 4.5, 'An autonomous research institute under the Department of Science and Technology, dedicated to geological studies of the Himalayan region.', NULL),
('DAV (PG) College Dehradun', 'dav-pg-college-dehradun', 'COLLEGE', 'Karanpur, Dehradun', 30.3291, 78.0255, 'https://davpgcollege.in', 4.0, 'One of the oldest and most prestigious colleges in Dehradun, affiliated to HNB Garhwal University, offering UG and PG programs.', NULL),

-- Libraries
('Dehradun Public Library', 'dehradun-public-library', 'LIBRARY', 'Rajpur Road, Dehradun', 30.3398, 78.0520, NULL, 4.0, 'The main public library in Dehradun, housing an extensive collection of books, periodicals and newspapers for the community.', NULL),
('British Council Library Dehradun', 'british-council-library-dehradun', 'LIBRARY', '16 EC Road, Dehradun', 30.3260, 78.0410, 'https://britishcouncil.in', 4.2, 'A branch of the British Council offering a curated collection of English literature, digital resources and cultural events.', NULL),

-- Coaching
('Aakash Institute Dehradun', 'aakash-institute-dehradun', 'COACHING', 'Rajpur Road, Dehradun', 30.3350, 78.0500, 'https://aakash.ac.in', 4.1, 'A leading coaching institute for medical (NEET) and engineering (JEE) entrance exams with experienced faculty and proven results.', NULL),
('Allen Career Institute Dehradun', 'allen-career-institute-dehradun', 'COACHING', 'Rajpur Road, Dehradun', 30.3330, 78.0480, 'https://allen.ac.in', 4.2, 'One of India''s largest coaching networks specializing in IIT-JEE, NEET and Olympiad preparation with a strong track record.', NULL);