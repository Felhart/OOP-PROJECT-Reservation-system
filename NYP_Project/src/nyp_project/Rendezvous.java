/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nyp_project;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Mehmet
 */
public class Rendezvous implements java.io.Serializable{
    private Date dateTime;
    private Patient patient;
    private Doctor doctor;

    public Rendezvous(Date dateTime, Patient patient, Doctor doctor) {
        this.dateTime = dateTime;
        this.patient = patient;
        this.doctor = doctor;
        
    }

    public Date getDateTime() {
        return dateTime;
    }
    
    
    
    public String toString(){
        int m = dateTime.getMonth()+ 1;
        int y = dateTime.getYear()+1900 ;
        return "Date: " + dateTime.getDate()+"."+ m +"." + y + " Patient: " + patient.getName() + " Doctor: " + doctor.getName()+ "\n" ;
    }
    
    
    
    
    
    
}
