/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nyp_project;
import junit.framework.TestCase;
import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import java.util.Date;
import nyp_project.CRS;
import nyp_project.Doctor;
import nyp_project.Hospital;
import nyp_project.IDException;
import nyp_project.Patient;
import nyp_project.Schedule;
import nyp_project.Section;


public class CRSTest extends TestCase{
    private CRS crs;
    private Hospital hospital;
    private Patient patient;
    private Doctor doctor;
    private Section section;
    private Schedule schedule;
    
    public void setUp() {
        crs = new CRS();
        

        hospital = new Hospital(1, "Medicar");
        section = new Section("Ortopedi", 101);
        doctor = new Doctor(1001, new Schedule(10), "Murat", 123456789L);
        schedule = doctor.getSchedule();
        

        hospital.addSection(section);
        section.addDoctor(doctor);

        crs.addHospital(hospital);
        

        patient = new Patient("Ali", 987654321L);
        crs.addPatient(patient);
    }
    
    @Test
    public void testMakeRendezvousSuccessfully() throws IDException {
        Date desiredDate = new Date();
        boolean result = crs.makeRandezvous(patient.getNational_id(), hospital.getId(), section.getId(), doctor.getDiploma_id(), desiredDate);


        assertTrue("Randevu başarıyla yapılmadı", result);

    }

    @Test
    public void testMakeRendezvousIdCannotFound() throws IDException {
        try {

            Date desiredDate = new Date(); 
            crs.makeRandezvous(111111111, hospital.getId(), section.getId(), doctor.getDiploma_id(), desiredDate);
        } catch (IDException e) {

            assertEquals("Patient id cannot be found", e.getMessage());
        }
    }
}

