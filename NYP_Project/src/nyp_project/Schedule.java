/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nyp_project;

import java.io.Serializable;
import java.time.Year;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedList;

/**
 *
 * @author Mehmet
 */
public class Schedule implements java.io.Serializable{
    private LinkedList<Rendezvous> sessions;
    private int maxPatientPerDay;
    private Doctor doctor;

    public Schedule (int maxPatientPerDay) {
        sessions = new LinkedList<>();
        this.maxPatientPerDay = maxPatientPerDay;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }
    
    
    
    public boolean addRendezvous(Patient p, Date desired){
        Calendar c1 = Calendar.getInstance();
        c1.setTime(desired);
        Calendar c2 = Calendar.getInstance();
        int reservationCount = 1;
        
        for(Rendezvous session:sessions){
            c2.setTime(session.getDateTime());
            if(c2.get(Calendar.YEAR)== c1.get(Calendar.YEAR) && c2.get(Calendar.DAY_OF_YEAR) == c1.get(Calendar.DAY_OF_YEAR)){
                reservationCount++;
            }
        }
        
        if(reservationCount > maxPatientPerDay){
            return false;
        }
        
        Rendezvous r = new Rendezvous(desired, p, doctor);
        sessions.add(r);
        return sessions.contains(r);
         
    }

    public LinkedList<Rendezvous> getSessions() {
        return sessions;
    }
    
    
    
    
}
