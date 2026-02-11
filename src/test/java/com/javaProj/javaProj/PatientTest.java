// package com.javaProj.javaProj;

// import java.util.List;
// import static org.junit.jupiter.api.Assertions.*;
// import org.slf4j.Logger;
// import org.slf4j.LoggerFactory;
// import org.junit.jupiter.api.Test;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.boot.test.context.SpringBootTest;
// import org.springframework.data.domain.Page;
// import org.springframework.data.domain.PageRequest;

// import com.javaProj.javaProj.entity.PatientEntity;
// import com.javaProj.javaProj.repository.PatientRepository;
// import com.javaProj.javaProj.service.PatientService;

// import jakarta.transaction.Transactional;

// @SpringBootTest
// public class PatientTest {
//     @Autowired
//     private PatientRepository patientRepository;

//     @Autowired
//     private PatientService patientService;

//     private static final Logger log = LoggerFactory.getLogger(PatientTest.class);

//     @Test
//     public void testPatientRepository(){
//         List<PatientEntity> patients =  patientRepository.findAll();
//         System.out.println("Patients: " + patients);
//         assertNotNull(patients);
//     }

//     @Test
//     public void testPatientService(){
//         List<PatientEntity> patients = patientService.getPatient();
//         System.out.println("Patients from service: " + patients);
//         log.info("Patients: {}", patients);
//     }

//     // @Test
//     // public void testAddPatient(){
//     //     PatientEntity newPatient = new PatientEntity();
//     //     // name , dob , email , gender
//     //     newPatient.setName("Joh oe");
//     //     newPatient.setDob(java.time.LocalDate.of(1990, 1, 1));
//     //     newPatient.setEmail("jo.doe@example.com");
//     //     newPatient.setGender("Female");
//     //     PatientEntity savedPatient = patientService.addPatient(newPatient);
//     //     assertNotNull(savedPatient.getId());
//     //     System.out.println("Added Patient: " + savedPatient);
//     // }

//     @Test
//     public void testGetPatientById(){
//         Long patientId = 1L; // Assuming a patient with ID 1 exists
//         PatientEntity patient = patientService.getPatientById(patientId);
//         assertNotNull(patient);
//         System.out.println("Patient with ID " + patientId + ": " + patient);
//     }

//     @Test
//     public void testFindByName(){
//         String name = "John Doe";
//         PatientEntity patient = patientRepository.findByName(name);
//         System.out.println("Patient with name " + name + ": " + patient);
//     }

//     @Test
//     public void testFindByGender(){
//         String gender = "Male";
//         List<PatientEntity> patients = patientRepository.findByGender(gender);
//         for(PatientEntity p : patients){
//             System.out.println("Patient with gender " + gender + ": " + p);
//         }
//     }

//     @Test
//     public void testCountPatientsByGender(){
//         List<Object[]> results = patientRepository.countPatientsByGender("Female");
//         for(Object[] result : results){
//             String gender = (String) result[0];
//             Long count = (Long) result[1];
//             System.out.println("Count of patients with gender " + gender + ": " + count);
//         }
//     }

//     @Test
//     @Transactional
//     public void testUpdatePatientEmailById(){
//         Long patientId = 1L; // Assuming a patient with ID 1 exists
//         String newEmail = "lakshya.email@example.com";
//         int updatedRows = patientRepository.updatePatientEmailById(patientId, newEmail);
//         System.out.println("Updated rows: " + updatedRows);

//         List<PatientEntity> patients =  patientRepository.findAll();
//         for(PatientEntity p : patients){
//             System.out.println("Patient: " + p);
//         }
//     } 

//     //test ki update query last m rollback ho jaati h toh effective changes db m nhi dikhenge

//     //pagable
//     @Test
//     public void testFindAllPatientsNativeQueryWithPagination(){
//         Page<PatientEntity> page1 = patientRepository.findAllPatientsNativeQuery(PageRequest.of(0, 2)); //we have multiple sorting options too in pagereq
//         System.out.println("Page 1 Patients: " + page1.getContent());
//         System.out.println("Total Pages: " + page1.getTotalPages());
//         System.out.println("Total Elements: " + page1.getTotalElements());

//         Page<PatientEntity> page2 = patientRepository.findAllPatientsNativeQuery(PageRequest.of(1, 2));
//         System.out.println("Page 2 Patients: " + page2.getContent());
//     }
// }
