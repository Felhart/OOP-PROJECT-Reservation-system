/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nyp_project;

/**
 *
 * @author Mehmet
 */
public class Doctor extends Person {
    private final int diploma_id;
    private Schedule schedule;

    public Doctor(int diploma_id, Schedule schedule, String name, long national_id) {
        super(name, national_id);
        this.diploma_id = diploma_id;
        this.schedule = schedule;
        schedule.setDoctor(this);
    }

    public Schedule getSchedule() {
        return schedule;
    }

    public String toString(){
        return "Doctor Name: " + super.getName() + " Doctor diplomaID:" + diploma_id + "\n";
    }

    public int getDiploma_id() {
        return diploma_id;
    }
  
    
    
    
    
}
