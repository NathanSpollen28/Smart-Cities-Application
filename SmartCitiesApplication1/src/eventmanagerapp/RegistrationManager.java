package eventmanagerapp;



/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author legoe
 */
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RegistrationManager {
    
    public static class Registration {
        private String residentId;
        private String residentName;
        private String address;
        private String eventType;
        
        public Registration(String residentId, String residentName, String address, String eventType) {
            this.residentId = residentId;
            this.residentName = residentName;
            this.address = address;
            this.eventType = eventType;
        }
        
        public String getResidentId(){ 
            return residentId; 
        }
        
        public String getResidentName(){ 
            return residentName; 
        }
        
        public String getAddress(){ return 
                address; 
        }
        
        public String getEventType(){ return 
                eventType;
        }
        
        @Override
        public String toString(){
            return "ID: " + residentId + " | Name: " + residentName
                    + " | Address: " + address + " | Event: " + eventType;
        }
        
        public String toFileString(){
            return residentId + "|" + residentName + "|" + address + "|" + eventType;
        }
    }
    
    private ArrayList<Registration> registrations;
    private static final String FILE_NAME = "registrations.txt";
   
    public RegistrationManager(){
        this.registrations = new ArrayList<>();
        loadRegistrationsFromFile();
    }
    
    //add a new reg to save in a file
    public boolean addRegistration(String residentId, String residentName, String address, String eventType) {
        // Prevent duplicate registration for the same ID and event type
        for (Registration reg : registrations) {
            if (reg.getResidentId().equalsIgnoreCase(residentId) &&
                reg.getEventType().equalsIgnoreCase(eventType)) {
                return false;
            }
        }
        registrations.add(new Registration(residentId, residentName, address, eventType));
        saveRegistrationsToFile();
        return true;
    }
    
    //  display for returning registrations
    public ArrayList<Registration> getAllRegistrations() {
        return registrations;
    }
    
    
    public String getFormattedRegistrations() {
        if (registrations.isEmpty()) {
            return "No residents registered yet.";
        }
        StringBuilder sb = new StringBuilder();
        for (Registration reg : registrations) {
            sb.append(reg.toString()).append("\n");
        }
        return sb.toString();
    }
    
    //  searche
    public List<Registration> searchRegistrations(String keyword) {
        String lower = keyword.toLowerCase();
        return registrations.stream()
                .filter(r -> r.getResidentId().toLowerCase().contains(lower) ||
                             r.getResidentName().toLowerCase().contains(lower) ||
                             r.getEventType().toLowerCase().contains(lower))
                .collect(Collectors.toList());
    }
    
    //  Delete function to remove registration by residentId and updates the file
    public boolean deleteRegistration(String residentId) {
        Registration toRemove = null;
        for (Registration reg : registrations) {
            if (reg.getResidentId().equalsIgnoreCase(residentId)) {
                toRemove = reg;
                break;
            }
        }
        if (toRemove != null) {
            registrations.remove(toRemove);
            saveRegistrationsToFile();
            return true;
        }
        return false;
    }
    
    //  file writing
    public void saveRegistrationsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Registration reg : registrations) {
                writer.write(reg.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving registrations: " + e.getMessage());
        }
    }

    // 6. file reading
    public void loadRegistrationsFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }
        registrations.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 4) {
                    registrations.add(new Registration(parts[0], parts[1], parts[2], parts[3]));
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading registrations: " + e.getMessage());
        }
    }
   
}
