# INSERT INTO patient_table (id, birth_date, created_at, email, gender, name, blood_group)
# VALUES
#     (1, '2002-06-23', '2023-11-01 10:23:45', 'n23@example.com', 'Male', 'Nisarg Solanki', 'O_POSITIVE'),
#     (2, '1998-04-15', '2023-11-01 10:23:45', 'rahul.shah@example.com', 'Male', 'Rahul Shah', 'B_POSITIVE'),
#     (3, '2000-09-25', '2023-11-02 14:12:33', 'priya.mehta@example.com', 'Female', 'Priya Mehta', 'O_POSITIVE'),
#     (4, '1995-01-12', '2023-11-03 08:45:10', 'arjun.patel@example.com', 'Male', 'Arjun Patel', 'A_NEGATIVE'),
#     (5, '2002-07-30', '2023-11-03 16:22:08', 'isha.desai@example.com', 'Female', 'Isha Desai', 'AB_POSITIVE'),
#     (6, '1999-12-10', '2023-11-04 09:30:55', 'dev.kapoor@example.com', 'Male', 'Dev Kapoor', 'O_NEGATIVE'),
#     (7, '1997-05-05', '2023-11-05 11:47:25', 'neha.rana@example.com', 'Female', 'Neha Rana', 'B_NEGATIVE'),
#     (8, '2001-03-18', '2023-11-05 18:19:10', 'rohan.jain@example.com', 'Male', 'Rohan Jain', 'A_NEGATIVE'),
#     (9, '1996-08-09', '2023-11-06 07:12:41', 'simran.gupta@example.com', 'Female', 'Simran Gupta', 'AB_NEGATIVE'),
#     (10, '2003-11-11', '2023-11-06 19:05:33', 'aman.verma@example.com', 'Male', 'Aman Verma', 'B_POSITIVE'),
#     (11, '1994-02-27', '2023-11-07 13:45:59', 'tanya.singh@example.com', 'Female', 'Tanya Singh', 'O_POSITIVE');
#
# INSERT INTO doctor (name, specialization, email)
# VALUES
#     ('Dr. Aarav Mehta', 'Cardiologist', 'aarav.mehta@hospital.com'),
#     ('Dr. Priya Sharma', 'Neurologist', 'priya.sharma@hospital.com'),
#     ('Dr. Karan Patel', 'Orthopedic Surgeon', 'karan.patel@hospital.com'),
#     ('Dr. Sneha Nair', 'Dermatologist', 'sneha.nair@hospital.com'),
#     ('Dr. Rohan Das', 'Pediatrician', 'rohan.das@hospital.com'),
#     ('Dr. Ishita Roy', 'Gynecologist', 'ishita.roy@hospital.com'),
#     ('Dr. Manish Gupta', 'Oncologist', 'manish.gupta@hospital.com'),
#     ('Dr. Kavita Menon', 'Ophthalmologist', 'kavita.menon@hospital.com'),
#     ('Dr. Arjun Verma', 'Psychiatrist', 'arjun.verma@hospital.com'),
#     ('Dr. Neha Singh', 'ENT Specialist', 'neha.singh@hospital.com');
#
#
#



# INSERT INTO patient_table (name, gender, birth_date, email, blood_group)
# VALUES
#     ('Aarav Sharma', 'MALE', '1990-05-10', 'aarav.sharma@example.com', 'O_POSITIVE'),
#     ('Diya Patel', 'FEMALE', '1995-08-20', 'diya.patel@example.com', 'A_POSITIVE'),
#     ('Dishant Verma', 'MALE', '1988-03-15', 'dishant.verma@example.com', 'A_POSITIVE'),
#     ('Neha Iyer', 'FEMALE', '1992-12-01', 'neha.iyer@example.com', 'AB_POSITIVE'),
#     ('Kabir Singh', 'MALE', '1993-07-11', 'kabir.singh@example.com', 'O_POSITIVE');

# INSERT INTO doctor (name, specialization, email)
# VALUES
#     ('Dr. Rakesh Mehta', 'Cardiology', 'rakesh.mehta@example.com'),
#     ('Dr. Sneha Kapoor', 'Dermatology', 'sneha.kapoor@example.com'),
#     ('Dr. Arjun Nair', 'Orthopedics', 'arjun.nair@example.com');
#
INSERT INTO appointment (appointment_time, reason, doctor_id, patient_id)
VALUES
    ('2025-07-01 10:30:00', 'General Checkup', 1, 2),
    ('2025-07-02 11:00:00', 'Skin Rash', 2, 2),
    ('2025-07-03 09:45:00', 'Knee Pain', 3, 3),
    ('2025-07-04 14:00:00', 'Follow-up Visit', 1, 1),
    ('2025-07-05 16:15:00', 'Consultation', 1, 4),
    ('2025-07-06 08:30:00', 'Allergy Treatment', 2, 5);