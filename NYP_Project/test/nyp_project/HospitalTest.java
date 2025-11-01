/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nyp_project;

import nyp_project.Hospital;
import nyp_project.Section;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;
import junit.framework.TestCase;
/**
 *
 * @author Mehmet
 */
public class HospitalTest extends TestCase {
    private Hospital hospital;
    private Section section1;
    private Section section2;

    @Before
    public void setUp() {
        hospital = new Hospital(1, "Medicar");
        section1 = new Section("Ortopedi", 1);
        section2 = new Section("Dahiliye", 2);
    }
    
    @Test
    public void testAddSectionSuccessfully(){
        hospital.addSection(section1);
        assertTrue("Ortopedi Eklendi",hospital.getSections().contains(section1));
    }
    
    @Test
    public void testGetSectionByID(){
        hospital.addSection(section2);
        Section s = hospital.getSection(2);
        assertEquals(s, section2);
    }
}
