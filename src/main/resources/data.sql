-- INSERT INTO patientsss(name , gender , dob , email) 
-- VALUES
--     ('John Doe ', 'Male', '1985-06-15', 'john.doe@example.com'),
--     ('Jane Smith', 'Female', '1975-08-22', 'jane.smith@example.com'),
--     ('Alice Johnson', 'Female', '1990-12-05', 'alice.johnson@example.com'); 

INSERT INTO patientsss (name, gender, dob, email)
VALUES
 ('John Doe', 'Male', '1985-06-15', 'john.doe@example.com'),
 ('Jane Smith', 'Female', '1975-08-22', 'jane.smith@example.com'),
 ('Alice Johnson', 'Female', '1990-12-05', 'alice.johnson@example.com')
ON CONFLICT (email) DO NOTHING;


-- //insert doctors

-- INSERT INTO doctor_entity (name, specialization, email)
-- VALUES
--  ('Dr. Emily Carter', 'Cardiology', 'emily.carter@example.com'),
--  ('Dr. Michael Brown', 'Neurology', 'michael.brown@example.com'),
--  ('Dr. Sarah Wilson', 'Pediatrics', 'sarah.wilson@example.com');

-- insert appointments
-- INSERT INTO appointment_entity (patient_id, doctor_id, appointment_time, reason)
-- VALUES
--  (1, 1, '2024-07-01 10:00:00', 'Regular Checkup'),
--  (2, 2, '2024-07-02 14:30:00', 'Headache'),
--  (3, 3, '2024-07-03 09:00:00', 'Child Vaccination');
