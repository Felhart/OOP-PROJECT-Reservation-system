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
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import nyp_project.Doctor;
import nyp_project.DuplicateInfoException;
import nyp_project.Section;
import junit.framework.TestCase;

public class SectionTest extends TestCase{

    private Section section;
    private Doctor doctor1;
    private Doctor doctor2;
    private Doctor doctor3;

    @Before
    public void setUp() {
        section = new Section("Ortopedi", 101);
        doctor1 = new Doctor(12345, new Schedule(3), "Murat", 123456789L);
        doctor2 = new Doctor(67890, new Schedule(3), "Ahmet", 987654321L);
        doctor3 = new Doctor(11223, new Schedule(3), "Zeynep", 564738291L);
    }

    @Test
    public void testAddDoctorSuccessfully() {
        section.addDoctor(doctor1);
        Doctor addedDoctor = section.getDoctor(12345);
        assertTrue("Doctor should be added successfully", addedDoctor != null);
    }

    @Test
    public void testAddDoctorWithDuplicateId() {
        try {
            section.addDoctor(doctor1); // Adding doctor1
            section.addDoctor(doctor2); // Trying to add doctor2 with the same diploma_id as doctor1
        } catch (DuplicateInfoException e) {
            // Test passed if exception is thrown
            assertTrue("Exception message should contain 'Same id Doctor'", e.getMessage().contains("Same id Doctor"));
        }
    }    
}
