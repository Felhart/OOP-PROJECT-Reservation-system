/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nyp_project;

import java.io.Serializable;
import java.util.LinkedList;

/**
 *
 * @author Mehmet
 */
public class Section implements java.io.Serializable {
    
    private final int id;
    private String name;
    private LinkedList<Doctor> doctors;

    public Section(String name, int id ) {
        this.id = id;
        this.name = name;
        this.doctors = new LinkedList<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    
    
    
    public void listDoctors(){
        for(Doctor doctor:doctors){
            System.out.println(doctor.toString());
        }
    }
    
    public Doctor getDoctor(int diploma_id){
        for(Doctor doctor:doctors){
            if(doctor.getDiploma_id() == diploma_id){
                return doctor;
            }    
        }
        System.out.println("Doctor cannot find");
        return null;
        
    }

    public void addDoctor(Doctor doctor) throws DuplicateInfoException{
        for(Doctor d : doctors){
            if(d.getDiploma_id() == doctor.getDiploma_id()){
                throw new DuplicateInfoException("Same id Doctor");
            }
        }
        
        doctors.add(doctor);
        System.out.println("Doctor Eklendi");
        
    }
   
    public String toString(){
        String toplam = "Section " + name + " ID:" + id + " Doctors: ";
        for(Doctor doctor:doctors){
            toplam += doctor.getName()+" ("+doctor.getDiploma_id()+")   ";
            
        }
        toplam += "\n";
        return toplam;
    }
        
}
