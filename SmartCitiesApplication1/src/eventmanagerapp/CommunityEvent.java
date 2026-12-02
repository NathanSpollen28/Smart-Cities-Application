package eventmanagerapp;



/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Oran King
 */
public class CommunityEvent implements Displayable {
    private String name;
    private String date;
    private Location location;
    private String description;

    // Default constructor
    public CommunityEvent() {
        this.name = "Untitled Event";
        this.date = "TBD";
        this.location = new Location();
        this.description = "No description provided.";
    }

    // Constructor accepting a Location object (Composition)
    public CommunityEvent(String name, String date, Location location, String description) {
        this.name = name;
        this.date = date;
        this.location = location;
        this.description = description;
    }

    // Overloaded constructor accepting a String location
    public CommunityEvent(String name, String date, String locationName, String description) {
        this.name = name;
        this.date = date;
        this.location = new Location("LOC-001", locationName, locationName, "Local Area");
        this.description = description;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

    public Location getLocation() {
        return location;
    }

    public String getLocationName() {
        return location != null ? location.getVenueName() : "";
    }

    public String getDescription() {
        return description;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    // Overloaded setter in case another class passes a String
    public void setLocation(String locationName) {
        this.location = new Location("LOC-001", locationName, locationName, "Local Area");
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Polymorphic method overridden by subclasses
    @Override
    public String getEventDetails() {
        return "Event: " + name + " | Date: " + date + " | Location: " + location.toString() + " | Info: " + description;
    }

    // Helper for File Writing
    @Override
    public String toFileString() {
        return "GENERAL|" + name + "|" + date + "|" + getLocationName() + "|" + description;
    }

    @Override
    public String toString() {
        return name + " (" + date + ")";
    }
}
    
   