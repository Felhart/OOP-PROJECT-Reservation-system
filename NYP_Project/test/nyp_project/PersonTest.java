/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nyp_project;


import nyp_project.Person;
import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import junit.framework.TestCase; 

public class PersonTest extends TestCase{
    
    private Person person;

    @Before
    public void setUp() {
        person = new Person("Murat", 123456789L);
    }

    @Test
    public void testToString() {
        String expected = "Person name is Murat national id is 123456789";
        assertEquals(expected, person.toString());
    }

    @Test
    public void testGetName() {
        assertEquals("Murat", person.getName());
    }

    @Test
    public void testGetNationalId() {
        assertEquals(123456789L, person.getNational_id());
    }    
    
}
