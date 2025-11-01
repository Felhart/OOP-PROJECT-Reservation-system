/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nyp_project;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.io.Writer;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;

/**
 *
 * @author Mehmet
 */
public class CRS {
    private HashMap<Long,Patient> patients;
    private LinkedList<Rendezvous> rendezvous;
    private HashMap<Integer,Hospital> hospitals;
            
    public CRS() {
        this.patients = new HashMap<>();
        this.rendezvous = new LinkedList<>();
        this.hospitals = new HashMap<>();
    }
    
    public boolean addHospital(Hospital hospital){
        if(hospitals.containsKey(hospital.getId())){
            System.out.println("Hastane Mevcut");
            return false;
        }
        else{
            this.hospitals.put(hospital.getId(), hospital);
            System.out.println("Hastane eklendi");
            return true;
        }
        
    }
    
    public void addPatient(Patient patient){
        this.patients.put(patient.getNational_id(), patient);
        System.out.println("Hasta eklendi");
    }
    
    
    public boolean makeRandezvous(long patientID, int hospitalID, int sectionID, int diplomaID, Date desiredDate) throws IDException{
        
        Hospital hospital = hospitals.get(hospitalID);
        if(hospital ==  null){
            throw new IDException("Hospital id cannot be found");
        }
        
        Section section = hospital.getSection(sectionID); 
        if(section ==  null){
            throw new IDException("Section id cannot be found");
        }
        
        Doctor doctor = section.getDoctor(diplomaID); 
        if(doctor == null){
            throw new IDException("Doctor id cannot be found");
        }
        
        Patient patient = patients.get(patientID);
        if(patient ==  null){
            throw new IDException("Patient id cannot be found");
        }
        
        Schedule schedule = doctor.getSchedule();
        boolean result = schedule.addRendezvous(patient, desiredDate);
        
        if(result){
            Rendezvous r = new Rendezvous(desiredDate, patient,doctor);
            rendezvous.add(r);
            System.out.println("Rezervasyon Yapildi");
            return true;
        }
        
        return false;
    }
    
    
    public void saveTablesToDisk(String fullPath){
        try{
            ObjectOutputStream writer = new ObjectOutputStream(new FileOutputStream(fullPath));
            writer.writeObject(patients);
            writer.writeObject(rendezvous);
            writer.writeObject(hospitals);
            writer.close();
        }
        catch( IOException e){
            System.out.println("An excaption has occured ");
            e.printStackTrace();
        }
    }
    
    public void loadTablesToDisk(String fullPath){
        try{
            ObjectInputStream reader = new ObjectInputStream(new FileInputStream(fullPath));
            patients = (HashMap<Long, Patient>) reader.readObject();
            rendezvous = (LinkedList<Rendezvous>) reader.readObject();
            hospitals = (HashMap<Integer, Hospital>) reader.readObject();
            reader.close();
        }
        catch(IOException e){
            System.out.println("An error has occured while reading");
            e.printStackTrace();
        }
        catch(ClassNotFoundException e){
            System.out.println("A class cast excepiton has occured");
            e.printStackTrace();
        }
        
        
        
    }

    public HashMap<Integer, Hospital> getHospitals() {
        return hospitals;
    }

    public LinkedList<Rendezvous> getRendezvous() {
        return rendezvous;
    }

    public HashMap<Long, Patient> getPatients() {
        return patients;
    }
    
    
    
    
    
    
            
}
