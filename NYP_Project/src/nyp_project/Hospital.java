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
public class Hospital implements java.io.Serializable {
    private final int id;
    private String name;
    private LinkedList<Section> sections;

    public Hospital(int id, String name) {
        this.id = id;
        this.name = name;
        this.sections = new LinkedList<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LinkedList<Section> getSections() {
        return sections;
    }
    
    
    
    
    public Section getSection(int id){
        for(Section section:sections){
            if(section.getId() == id){
                return section;
            }
        }
        return null;
    }
    
    private Section getSection(String name){
        for(Section section:sections){
            if(section.getName() == name){
                return section;
            }
        }
        return null;
    }
   
    public void addSection(Section section) throws DuplicateInfoException{
        for(Section s:sections){
            if(s.getId() == section.getId()){
                throw new DuplicateInfoException("Same ID section");
            }
        }
        System.out.println("Section is Added");
        sections.add(section);
    }
    
    public String toString(){
        String toplam = "Hospital " + name + "ID:" + id+ "   Sections: ";
        for(Section section:sections){
            toplam += section.getName() + "("+section.getId()+")   ";
        }
        toplam += "\n";
        return toplam;
    }
}
