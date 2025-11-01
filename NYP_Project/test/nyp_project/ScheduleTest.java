/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nyp_project;

/**
 *
 * @author Mehmet
 */
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;
import java.util.Date;
import nyp_project.Doctor;
import nyp_project.Patient;
import nyp_project.Schedule;
import junit.framework.TestCase;

public class ScheduleTest extends TestCase{

    private Schedule schedule;
    private Doctor doctor;
    private Patient patient;
    private Date desiredTime;

    @Before
    public void setUp() {
        schedule = new Schedule(2); // Maksimum 3 randevu per day
        doctor = new Doctor(12345, schedule, "Murat", 123456789L);
        patient = new Patient("Jane Doe", 987654321L);
        desiredTime = new Date(2024, 1, 1); // Şu anki tarih ve saat
    }

    @Test
    public void testAddRendezvousSuccessfully() {
        boolean result = schedule.addRendezvous(patient, desiredTime);
        assertTrue("Randevu eklenemedi", result);
    }

    @Test
    public void testAddRendezvousMaxLimitExceeded() {
        // İlk 3 randevu eklenebilir
        schedule.addRendezvous(patient, desiredTime);
        schedule.addRendezvous(patient, desiredTime); 
        schedule.addRendezvous(patient, desiredTime);
        
        // Dördüncü randevu eklemeye çalışıyoruz (maksimum limit aşılıyor)
        boolean result = schedule.addRendezvous(patient, desiredTime);
        assertFalse("Maksimum randevu sayısı aşılmadı", result);
    }

}
