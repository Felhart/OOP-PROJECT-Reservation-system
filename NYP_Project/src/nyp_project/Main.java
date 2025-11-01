/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nyp_project;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Panel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Properties;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import org.jdatepicker.impl.JDatePanelImpl;
import org.jdatepicker.impl.JDatePickerImpl;
import org.jdatepicker.impl.UtilDateModel;

/**
 *
 * @author Mehmet
 */
public class Main {

    
    
    
    public static JFrame pano;
    public static JPanel anaPanel;
    public static JPanel buttonPanel;
    public static JPanel textPanel;    
    
    
    
    public static void main(String[] args) {
        
        String fullPath = "deneme.ser";
        CRS crs = new CRS();
        pano = new JFrame("Clinic Reservation System");
        pano.setSize(1000, 500);
        pano.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        

        
        anaPanel = new JPanel();
        anaPanel.setLayout(new BorderLayout());
        
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        
        //buttons
        JButton button1 = new JButton("Make Reservation");
        JButton button2 = new JButton("Save to Disk");
        JButton button3 = new JButton("Load to Disk");
        JButton button4 = new JButton("Show Reservations");
        JButton button5 = new JButton("Adding Operations");
        JButton button6 = new JButton("Show Infos");
        
        buttonPanel.add(button1);
        buttonPanel.add(button2);
        buttonPanel.add(button3);
        buttonPanel.add(button4);
        buttonPanel.add(button5);
        buttonPanel.add(button6);
        
        
        //date picker
        Properties p = new Properties();
        UtilDateModel model = new UtilDateModel();
        JDatePanelImpl tarihPaneli = new JDatePanelImpl(model, p);
        JDatePickerImpl tarihSecici = new JDatePickerImpl(tarihPaneli, new TarihFormatlama());
       
        buttonPanel.add(tarihSecici);

                
//texts
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        
        JLabel label1 = new JLabel("Patient ID");
        JTextField text1 = new JTextField();
        JLabel label2 = new JLabel("Hospital ID");
        JTextField text2 = new JTextField();
        JLabel label3 = new JLabel("Section ID");
        JTextField text3 = new JTextField();
        JLabel label4 = new JLabel("Diploma ID");
        JTextField text4 = new JTextField();
        
        textPanel.add(label1);
        textPanel.add(text1);
        textPanel.add(label2);
        textPanel.add(text2);
        textPanel.add(label3);
        textPanel.add(text3);
        textPanel.add(label4);
        textPanel.add(text4);
        
        button1.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                boolean x = crs.makeRandezvous(Long.parseLong(text1.getText()), Integer.parseInt(text2.getText()),Integer.parseInt(text3.getText()) , Integer.parseInt(text4.getText()), (java.util.Date)tarihSecici.getModel().getValue());
                
                if(x)JOptionPane.showMessageDialog(anaPanel, "Rezervasyon Başarılı");
            }
        });
        
        button2.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                crs.saveTablesToDisk(fullPath);
            }
        });
        
        
        button3.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                crs.loadTablesToDisk(fullPath);
            }
        });
        
        button4.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                
                JFrame rPano = new JFrame("Reservations");
                rPano.setSize(1000,500);
                rPano.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE) ;
                
                JTextArea textArea = new JTextArea();
                JScrollPane scrollPane = new JScrollPane(textArea);
                
                
                for(Rendezvous r : crs.getRendezvous()){
                    textArea.append(r.toString() + "\n");
                }
                rPano.add(scrollPane);

                
                rPano.setVisible(true);
                rPano.revalidate();
                rPano.repaint();
                
            }
        });
        
        button5.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                JFrame ePano = new JFrame("Management");
                ePano.setSize(500,200);
                JPanel panel = new JPanel();
                panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
                JButton b1 = new JButton("Add Section");
                JButton b2 = new JButton("Add Doctor");
                JButton b3 = new JButton("Add Patient");
                b1.setAlignmentX(Component.CENTER_ALIGNMENT);
                b2.setAlignmentX(Component.CENTER_ALIGNMENT);
                b3.setAlignmentX(Component.CENTER_ALIGNMENT);
                
                panel.add(b1);panel.add(Box.createVerticalStrut(10));panel.add(b2);panel.add(Box.createVerticalStrut(10));panel.add(b3);
                

                b1.addActionListener(new ActionListener(){
                    public void actionPerformed(ActionEvent e){
                        
                        ePano.setVisible(false);
                        JFrame p1 = new JFrame("Management");
                        p1.setSize(500, 500);
                        
                        JPanel panel2 = new JPanel();
                        panel2.setLayout(new BoxLayout(panel2,BoxLayout.Y_AXIS));
                        JLabel l1 = new JLabel("Which hospital will the section be added to?");
                        JTextField t1 = new JTextField();
                        JLabel l2 = new JLabel("Section ID");
                        JTextField t2= new JTextField();
                        JLabel l3 = new JLabel("Section Name");
                        JTextField t3 = new JTextField();
                        
                        JButton buton = new JButton("Add");
                             
                        buton.addActionListener(new ActionListener(){
                            public void actionPerformed(ActionEvent e){
                                if(crs.getHospitals().get(Integer.parseInt(t1.getText())).getSection(Integer.parseInt(t2.getText())) != null ){
                                    JOptionPane.showMessageDialog(panel2, "Eklenemedi. IDleri kontrol edin");
                                }
                                
                                crs.getHospitals().get(Integer.parseInt(t1.getText())).addSection(new Section(t3.getText(), Integer.parseInt(t2.getText())));
                            }
                        });
                        
                        
                        panel2.add(l1);panel2.add(t1);panel2.add(l2);panel2.add(t2);panel2.add(l3);panel2.add(t3);panel2.add(buton);
                        p1.add(panel2);   
                        p1.setVisible(true);                    
                    }
                });
                
                b2.addActionListener(new ActionListener(){
                    public void actionPerformed(ActionEvent e){
                        
                        ePano.setVisible(false);
                        JFrame p2 = new JFrame("Management");
                        p2.setSize(500, 500);
                        
                        JPanel panel3 = new JPanel();
                        panel3.setLayout(new BoxLayout(panel3,BoxLayout.Y_AXIS));
                        JLabel l1 = new JLabel("Enter MaxPatientPerDay for Doctor Schedule?");
                        JTextField t1 = new JTextField();
                        JLabel l2 = new JLabel("diploma ID");
                        JTextField t2= new JTextField();
                        JLabel l3 = new JLabel("national ID");
                        JTextField t3 = new JTextField();
                        JLabel l4 = new JLabel("Doctor Name");
                        JTextField t4 = new JTextField();
                        JLabel l5 = new JLabel("Which hospital will the doctor be added to?");
                        JTextField t5 = new JTextField();
                        JLabel l6 = new JLabel("Which section will the doctor be added to?");
                        JTextField t6 = new JTextField();
                        
                        JButton buton = new JButton("Add");
                             
                        buton.addActionListener(new ActionListener(){
                            public void actionPerformed(ActionEvent e){
                                if(   crs.getHospitals().get(Integer.parseInt(t5.getText())).getSection(Integer.parseInt(t6.getText())).getDoctor(Integer.parseInt(t2.getText())) != null  ){
                                    JOptionPane.showMessageDialog(panel3, "Eklenemedi. IDleri kontrol edin");

                                }
                                crs.getHospitals().get(Integer.parseInt(t5.getText())).getSection(Integer.parseInt(t6.getText())).addDoctor(new Doctor(Integer.parseInt(t2.getText()),new Schedule(Integer.parseInt(t1.getText())),t4.getText(),Long.parseLong(t3.getText())));
                                
                            }
                        });
                        
                        
                        panel3.add(l1);panel3.add(t1);panel3.add(l2);panel3.add(t2);panel3.add(l3);panel3.add(t3);
                        panel3.add(l4);panel3.add(t4);panel3.add(l5);panel3.add(t5);panel3.add(l6);panel3.add(t6);
                        panel3.add(buton);
                        p2.add(panel3);   
                        p2.setVisible(true);                    
                    }
                });

                b3.addActionListener(new ActionListener(){
                    public void actionPerformed(ActionEvent e){
                        
                        ePano.setVisible(false);
                        JFrame p1 = new JFrame("Management");
                        p1.setSize(500, 500);
                        
                        JPanel panel2 = new JPanel();
                        panel2.setLayout(new BoxLayout(panel2,BoxLayout.Y_AXIS));
                        JLabel l1 = new JLabel("Patient Name");
                        JTextField t1 = new JTextField();
                        JLabel l2 = new JLabel("Patient National ID");
                        JTextField t2= new JTextField();

                        
                        JButton buton = new JButton("Add");
                             
                        buton.addActionListener(new ActionListener(){
                            public void actionPerformed(ActionEvent e){
                                crs.getPatients().put(Long.parseLong(t2.getText()),new Patient(t1.getText(),Long.parseLong(t2.getText())));
                            }
                        });
                        
                        
                        panel2.add(l1);panel2.add(t1);panel2.add(l2);panel2.add(t2);panel2.add(buton);
                        p1.add(panel2);   
                        p1.setVisible(true);                    
                    }
                });
                
                
                ePano.add(panel);
                ePano.setVisible(true);
            }
        });
        
        button6.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                JFrame p1 = new JFrame("Management");
                p1.setSize(1000, 500);
                JTextArea textArea = new JTextArea();
                
                for(HashMap.Entry<Integer,Hospital> hospital: crs.getHospitals().entrySet() ){
                    textArea.append(hospital.getValue().toString());
                    for(Section section:hospital.getValue().getSections()){
                        textArea.append(section.toString());
                    }
                    textArea.append("\n\n");
                }
                
                textArea.append("\n\nPATIENT ID\n");
                for(HashMap.Entry<Long,Patient> patient: crs.getPatients().entrySet()){
                    textArea.append("Name: " + patient.getValue().getName()+ "  ID: "+patient.getKey()+"\n");
                }
                
                
                p1.add(textArea);
                p1.setVisible(true);
            }
        });
        

        
        anaPanel.add(buttonPanel, BorderLayout.NORTH);
        anaPanel.add(textPanel, BorderLayout.CENTER);
        
        
        
        
        pano.add(anaPanel);
        pano.setVisible(true);
        
        
        
        
         
        
        Hospital h1 = new Hospital(1, "Ataturk Devlet Hastanesi");
        Hospital h2 = new Hospital(2, "Medicar");
        
        Patient p1 = new Patient("Murat", 123456789L);
        Patient p2 = new Patient("Mustafa", 987654321L);
             
        Section s1 = new Section("Dahiliye", 1);
        Section s2 = new Section("Ortopedi", 2);
        Section s3 = new Section("Genel Cerrahi",3);
        Section s4 = new Section("Uroloji",4);
        
        Schedule schedule1 = new Schedule(5);
        Schedule schedule2 = new Schedule(6);
        Schedule schedule3 = new Schedule(4);
        Schedule schedule4 = new Schedule(3);
        Schedule schedule5 = new Schedule(3);
        
        Doctor d1 = new Doctor(1, schedule1, "Kazım", 123123123L);
        Doctor d2 = new Doctor(2, schedule2, "Rıza", 321321321L);
        Doctor d3 = new Doctor(3, schedule3, "Mithat",789789789L);
        Doctor d4 = new Doctor(4, schedule4, "Mine", 999999999L);
        Doctor d5 = new Doctor(5, schedule5, "Kaan", 987654312L);
        
        s1.addDoctor(d1);s1.addDoctor(d2);
        s3.addDoctor(d3);s4.addDoctor(d4);
        s2.addDoctor(d5);
        h1.addSection(s1);h1.addSection(s2);
        h2.addSection(s3);h2.addSection(s4);
        
        crs.addHospital(h1);crs.addHospital(h2);
        crs.addPatient(p1);crs.addPatient(p2);
                    
        
    }
    
}
