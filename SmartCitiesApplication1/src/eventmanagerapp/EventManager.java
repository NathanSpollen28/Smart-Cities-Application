package eventmanagerapp;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Oran King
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

public class EventManager {
    
    private ArrayList<CommunityEvent> events;
    private static final String FILE_NAME = "events.txt";
    
    //start of the array list
    public EventManager() {
        this.events = new ArrayList<>();
    }
    
    // Displays via CommunityEvents
    public void addEvent(CommunityEvent event) {
        events.add(event);
    }
    
    // returns the arary
    public ArrayList<CommunityEvent> getAllEvents() {
        return events;
    }
    
    public String getFormattedEventList() {
        if (events.isEmpty()) {
            return "No community events scheduled.";
        }
        StringBuilder sb = new StringBuilder();
        for (CommunityEvent event : events) {
            sb.append(event.getEventDetails()).append("\n");
        }
        return sb.toString();
    }
    
    // search functionality
    public List<CommunityEvent> searchEvents(String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return events.stream()
                .filter(e -> e.getName().toLowerCase().contains(lowerKeyword) ||
                             e.getLocation().toString().toLowerCase().contains(lowerKeyword))
                .collect(Collectors.toList());
    }

    public boolean deleteEvent(String eventName) {
        CommunityEvent eventToDelete = null;
        for (CommunityEvent event : events) {
            if (event.getName().equalsIgnoreCase(eventName)) {
                eventToDelete = event;
                break;
            }
        }
        if (eventToDelete != null) {
            events.remove(eventToDelete);
            return true;
        }
        return false;
    }
    
    // file writing
    public void saveEventsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (CommunityEvent event : events) {
                writer.write(event.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving events: " + e.getMessage());
        }
    }

    // file reading
   public void loadEventsFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }
        events.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 6) {
                    if (parts[0].equals("TREE")) {
                        events.add(new TreePlantingEvent(parts[1], parts[2], parts[3], parts[4], Integer.parseInt(parts[5])));
                    } else if (parts[0].equals("CLEANUP")) {
                        events.add(new CleanUpEvent(parts[1], parts[2], parts[3], parts[4], parts[5]));
                    }
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error loading events: " + e.getMessage());
        }
    }
}