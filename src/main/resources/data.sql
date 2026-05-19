-- ============================================================
--  TELESURVEILLANCE MEDICALE — Simulation Data
--  Auto-loaded on first startup by DatabaseInitializer.java
--  Only runs if tables are empty.
-- ============================================================

-- ── DOCTORS ───────────────────────────────────────────────
INSERT INTO doctor (first_name, last_name, email, specialization) VALUES
('Karim',    'Idrissi',    'k.idrissi@hospital.ma',      'Cardiologie'),
('Nadia',    'Bensouda',   'n.bensouda@hospital.ma',     'Medecine Interne'),
('Rachid',   'Kettani',    'r.kettani@hospital.ma',      'Reanimation'),
('Samira',   'Lahlou',     's.lahlou@hospital.ma',       'Neurologie'),
('Amine',    'Tazi',       'a.tazi@hospital.ma',         'Endocrinologie'),
('Houda',    'Marrakchi',  'h.marrakchi@hospital.ma',    'Pneumologie');

-- ── PATIENTS ──────────────────────────────────────────────
INSERT INTO patient (first_name, last_name, email, phone) VALUES
('Youssef',   'Benmoussa',  'youssef.benmoussa@patient.ma',  '0661234567'),
('Khadija',   'El Fassi',   'khadija.elfassi@patient.ma',    '0672345678'),
('Omar',      'Tahiri',     'omar.tahiri@patient.ma',         '0683456789'),
('Fatima',    'Chraibi',    'fatima.chraibi@patient.ma',      '0694567890'),
('Hassan',    'Alami',      'hassan.alami@patient.ma',        '0615678901'),
('Zineb',     'Ouazzani',   'zineb.ouazzani@patient.ma',      '0626789012'),
('Mehdi',     'Berrada',    'mehdi.berrada@patient.ma',       '0637890123'),
('Aicha',     'Senhaji',    'aicha.senhaji@patient.ma',       '0648901234');

-- ── MEASUREMENTS ──────────────────────────────────────────
-- Patient 1 (Youssef) — escalating cardiac emergency
INSERT INTO measurement (patient_id, temperature, heart_rate, blood_pressure, blood_glucose, oxygen_saturation, measured_at, notes) VALUES
(1, 37.1, 72,  '118/76', 88.0,  98.0, NOW() - INTERVAL 4 DAY,    'Bilan initial, stable'),
(1, 37.4, 88,  '130/82', 92.0,  97.0, NOW() - INTERVAL 3 DAY,    'Legere elevation tension'),
(1, 37.8, 102, '138/90', 96.0,  96.0, NOW() - INTERVAL 2 DAY,    'Tachycardie apparente'),
(1, 38.1, 115, '148/94', 98.0,  96.0, NOW() - INTERVAL 1 DAY,    'Tachycardie moderee'),
(1, 38.9, 138, '162/100',105.0, 93.0, NOW() - INTERVAL 2 HOUR,   'URGENCE: tachycardie severe + fievre');

-- Patient 2 (Khadija) — progressive oxygen desaturation
INSERT INTO measurement (patient_id, temperature, heart_rate, blood_pressure, blood_glucose, oxygen_saturation, measured_at, notes) VALUES
(2, 36.8, 78,  '122/78', 91.0,  97.0, NOW() - INTERVAL 5 DAY,    'Bilan routine'),
(2, 37.0, 82,  '124/80', 89.0,  96.0, NOW() - INTERVAL 3 DAY,    'Normal'),
(2, 37.2, 88,  '126/82', 92.0,  95.0, NOW() - INTERVAL 2 DAY,    'Suivi standard'),
(2, 37.3, 90,  '128/84', 94.0,  92.0, NOW() - INTERVAL 6 HOUR,   'Saturation en baisse'),
(2, 37.6, 98,  '132/88', 97.0,  88.0, NOW() - INTERVAL 1 HOUR,   'CRITIQUE: hypoxemie severe');

-- Patient 3 (Omar) — diabetic with fever
INSERT INTO measurement (patient_id, temperature, heart_rate, blood_pressure, blood_glucose, oxygen_saturation, measured_at, notes) VALUES
(3, 36.9, 74,  '126/80', 110.0, 97.0, NOW() - INTERVAL 6 DAY,    'Glycemie elevee connue'),
(3, 37.2, 79,  '128/82', 118.0, 96.0, NOW() - INTERVAL 4 DAY,    'Surveillance diabete'),
(3, 37.6, 85,  '130/84', 128.0, 96.0, NOW() - INTERVAL 2 DAY,    'Glycemie toujours haute'),
(3, 38.4, 95,  '136/88', 145.0, 95.0, NOW() - INTERVAL 1 DAY,    'Fievre + hyperglycemie'),
(3, 39.2, 108, '140/92', 162.0, 94.0, NOW() - INTERVAL 3 HOUR,   'ALERTE: fievre critique');

-- Patient 4 (Fatima) — bradycardia progression
INSERT INTO measurement (patient_id, temperature, heart_rate, blood_pressure, blood_glucose, oxygen_saturation, measured_at, notes) VALUES
(4, 36.6, 62,  '116/74', 85.0,  98.0, NOW() - INTERVAL 5 DAY,    'Normal'),
(4, 36.5, 58,  '112/72', 83.0,  97.0, NOW() - INTERVAL 3 DAY,    'FC un peu basse'),
(4, 36.4, 54,  '110/71', 82.0,  97.0, NOW() - INTERVAL 2 DAY,    'Bradycardie legere'),
(4, 36.3, 52,  '108/70', 81.0,  96.0, NOW() - INTERVAL 1 DAY,    'Bradycardie persistante'),
(4, 36.2, 46,  '104/68', 79.0,  96.0, NOW() - INTERVAL 4 HOUR,   'ALERTE: bradycardie critique');

-- Patient 5 (Hassan) — healthy baseline
INSERT INTO measurement (patient_id, temperature, heart_rate, blood_pressure, blood_glucose, oxygen_saturation, measured_at, notes) VALUES
(5, 36.7, 68,  '118/76', 87.0,  98.0, NOW() - INTERVAL 3 DAY,    'Bilan routine, RAS'),
(5, 36.8, 70,  '120/78', 89.0,  99.0, NOW() - INTERVAL 2 DAY,    'Tres bon etat general'),
(5, 36.9, 72,  '119/77', 88.0,  98.0, NOW() - INTERVAL 1 DAY,    'Stable'),
(5, 36.8, 71,  '120/76', 87.0,  98.0, NOW() - INTERVAL 2 HOUR,   'Controle de routine');

-- Patient 6 (Zineb) — recovering, alerts resolved
INSERT INTO measurement (patient_id, temperature, heart_rate, blood_pressure, blood_glucose, oxygen_saturation, measured_at, notes) VALUES
(6, 39.1, 112, '150/96', 102.0, 94.0, NOW() - INTERVAL 5 DAY,    'Admission: infection respiratoire'),
(6, 38.6, 100, '144/90', 98.0,  95.0, NOW() - INTERVAL 4 DAY,    'Sous antibiotiques'),
(6, 38.0, 92,  '138/86', 94.0,  96.0, NOW() - INTERVAL 3 DAY,    'Amelioration nette'),
(6, 37.4, 82,  '128/80', 90.0,  97.0, NOW() - INTERVAL 1 DAY,    'Bonne evolution'),
(6, 37.0, 74,  '122/78', 88.0,  98.0, NOW() - INTERVAL 3 HOUR,   'Quasi-guerison');

-- Patient 7 (Mehdi) — mixed mild alerts
INSERT INTO measurement (patient_id, temperature, heart_rate, blood_pressure, blood_glucose, oxygen_saturation, measured_at, notes) VALUES
(7, 37.3, 82,  '132/84', 96.0,  97.0, NOW() - INTERVAL 3 DAY,    'Bilan initial'),
(7, 37.6, 88,  '136/86', 99.0,  96.0, NOW() - INTERVAL 2 DAY,    'Legere tension'),
(7, 37.9, 104, '142/90', 104.0, 95.0, NOW() - INTERVAL 1 DAY,    'Tachycardie legere + HTA'),
(7, 38.2, 112, '148/94', 108.0, 94.0, NOW() - INTERVAL 5 HOUR,   'Evolution a surveiller');

-- Patient 8 (Aicha) — low oxygen + mild fever
INSERT INTO measurement (patient_id, temperature, heart_rate, blood_pressure, blood_glucose, oxygen_saturation, measured_at, notes) VALUES
(8, 36.9, 76,  '118/74', 86.0,  97.0, NOW() - INTERVAL 4 DAY,    'Normal'),
(8, 37.4, 84,  '122/78', 88.0,  95.0, NOW() - INTERVAL 2 DAY,    'Legere fatigue'),
(8, 38.0, 90,  '126/80', 91.0,  93.0, NOW() - INTERVAL 1 DAY,    'Saturation basse'),
(8, 38.3, 94,  '128/82', 93.0,  91.0, NOW() - INTERVAL 3 HOUR,   'Surveillance rapprochee');

-- ── ALERTS ────────────────────────────────────────────────
-- Patient 1 — cardiac (2 NEW HIGH)
INSERT INTO alert (patient_id, measurement_id, alert_type, severity, message, status, created_at) VALUES
(1, 3,  'HEART_RATE',        'MEDIUM', 'Frequence cardiaque elevee: 102 bpm',                 'ACKNOWLEDGED', NOW() - INTERVAL 2 DAY),
(1, 4,  'HEART_RATE',        'MEDIUM', 'Frequence cardiaque elevee: 115 bpm',                 'ACKNOWLEDGED', NOW() - INTERVAL 1 DAY),
(1, 5,  'HEART_RATE',        'HIGH',   'Frequence cardiaque critique: 138 bpm',               'NEW',          NOW() - INTERVAL 2 HOUR),
(1, 5,  'TEMPERATURE',       'MEDIUM', 'Temperature anormale: 38.9 degC',                     'NEW',          NOW() - INTERVAL 2 HOUR);

-- Patient 2 — oxygen (1 NEW HIGH)
INSERT INTO alert (patient_id, measurement_id, alert_type, severity, message, status, created_at) VALUES
(2, 8,  'OXYGEN_SATURATION', 'MEDIUM', 'Saturation O2 basse: 92%',                           'ACKNOWLEDGED', NOW() - INTERVAL 6 HOUR),
(2, 9,  'OXYGEN_SATURATION', 'HIGH',   'Saturation O2 critique: 88% (seuil: 90%)',            'NEW',          NOW() - INTERVAL 1 HOUR);

-- Patient 3 — fever + glucose (2 NEW)
INSERT INTO alert (patient_id, measurement_id, alert_type, severity, message, status, created_at) VALUES
(3, 13, 'TEMPERATURE',       'MEDIUM', 'Temperature anormale: 38.4 degC',                     'RESOLVED',     NOW() - INTERVAL 1 DAY),
(3, 14, 'TEMPERATURE',       'HIGH',   'Temperature critique: 39.2 degC (seuil: 39.0)',       'NEW',          NOW() - INTERVAL 3 HOUR),
(3, 14, 'HEART_RATE',        'MEDIUM', 'Frequence cardiaque elevee: 108 bpm',                 'NEW',          NOW() - INTERVAL 3 HOUR);

-- Patient 4 — bradycardia (1 NEW HIGH)
INSERT INTO alert (patient_id, measurement_id, alert_type, severity, message, status, created_at) VALUES
(4, 18, 'HEART_RATE',        'MEDIUM', 'Frequence cardiaque basse: 52 bpm',                   'ACKNOWLEDGED', NOW() - INTERVAL 1 DAY),
(4, 19, 'HEART_RATE',        'HIGH',   'Frequence cardiaque critique: 46 bpm',                'NEW',          NOW() - INTERVAL 4 HOUR);

-- Patient 6 — all resolved (recovery)
INSERT INTO alert (patient_id, measurement_id, alert_type, severity, message, status, created_at) VALUES
(6, 20, 'TEMPERATURE',       'HIGH',   'Temperature critique: 39.1 degC',                    'RESOLVED',     NOW() - INTERVAL 5 DAY),
(6, 20, 'HEART_RATE',        'MEDIUM', 'Frequence cardiaque elevee: 112 bpm',                 'RESOLVED',     NOW() - INTERVAL 5 DAY),
(6, 20, 'OXYGEN_SATURATION', 'MEDIUM', 'Saturation O2 basse: 94%',                           'RESOLVED',     NOW() - INTERVAL 5 DAY);

-- Patient 7 — medium alerts, acknowledged
INSERT INTO alert (patient_id, measurement_id, alert_type, severity, message, status, created_at) VALUES
(7, 35, 'HEART_RATE',        'MEDIUM', 'Frequence cardiaque elevee: 104 bpm',                 'ACKNOWLEDGED', NOW() - INTERVAL 1 DAY),
(7, 36, 'HEART_RATE',        'MEDIUM', 'Frequence cardiaque elevee: 112 bpm',                 'NEW',          NOW() - INTERVAL 5 HOUR),
(7, 36, 'TEMPERATURE',       'MEDIUM', 'Temperature anormale: 38.2 degC',                     'NEW',          NOW() - INTERVAL 5 HOUR);

-- Patient 8 — low oxygen, new
INSERT INTO alert (patient_id, measurement_id, alert_type, severity, message, status, created_at) VALUES
(8, 39, 'OXYGEN_SATURATION', 'MEDIUM', 'Saturation O2 basse: 93%',                           'ACKNOWLEDGED', NOW() - INTERVAL 1 DAY),
(8, 40, 'OXYGEN_SATURATION', 'MEDIUM', 'Saturation O2 basse: 91%',                           'NEW',          NOW() - INTERVAL 3 HOUR),
(8, 40, 'TEMPERATURE',       'MEDIUM', 'Temperature anormale: 38.3 degC',                     'NEW',          NOW() - INTERVAL 3 HOUR);
