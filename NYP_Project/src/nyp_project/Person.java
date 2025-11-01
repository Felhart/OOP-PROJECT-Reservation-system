/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nyp_project;

import java.io.Serializable;

/**
 *
 * @author Mehmet
 */
public class Person implements java.io.Serializable{
    private String name;
    private final long national_id;

    public Person(String name, long national_id) {
        this.name = name;
        this.national_id = national_id;
    }
    
    
    @Override
    public String toString(){
        return "Person name is "+ name + " national id is " + national_id;
    }

    public String getName() {
        return name;
    }

    public long getNational_id() {
        return national_id;
    }

    
    
}
