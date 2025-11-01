/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nyp_project;

import junit.framework.TestCase;
import nyp_project.Doctor;
import nyp_project.Schedule;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import org.junit.Before;
import org.junit.Test;

public class DoctorTest extends TestCase{

    private Doctor doctor;
    private Schedule schedule;

    @Before
    public void setUp() {
        schedule = new Schedule(5); // Varsayımsal bir Schedule sınıfı örneği
        doctor = new Doctor(12345, schedule, "Murat", 123456789L);
    }

    @Test
    public void testGetDiplomaId() {
        assertEquals(12345, doctor.getDiploma_id());
    }

    @Test
    public void testGetSchedule() {
        assertNotNull("Schedule should not be null", doctor.getSchedule());
        assertEquals(schedule, doctor.getSchedule());
    }

    @Test
    public void testToString() {
        String expected = "Doctor Name: Murat Doctor diplomaID:12345\n";
        assertEquals(expected, doctor.toString());
    }

    @Test
    public void testGetName() {
        assertEquals("Murat", doctor.getName());
    }
}

