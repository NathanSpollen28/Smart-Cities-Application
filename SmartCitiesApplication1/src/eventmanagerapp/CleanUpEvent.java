package eventmanagerapp;



/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Oran King
 */
public class CleanUpEvent extends CommunityEvent {
    
    //subclass
    private String equipmentProvided;
    
    //default constructor
    public CleanUpEvent(){
    super();
    this.equipmentProvided = "Gloves and litter pickers";
    }
    
    public CleanUpEvent(String name, String date, String location, String description) {
        super(name, date, location, description);
        this.equipmentProvided = "Gloves and litter pickers";
    }
    
    public CleanUpEvent(String name, String date, String location, String description, String equipmentProvided) {
        super(name,date, location, description);
        this.equipmentProvided = equipmentProvided;
    }
    
    //getter
    public String getEquipmentProvided() {
        return equipmentProvided;
    }
    
    //setter
    public void setEquipmentProvided(String equipmentProvided) {
        this.equipmentProvided = equipmentProvided;
    }
    
    //Polymorphism 
    @Override
    public String getEventDetails() {
        return "[Clean-Up] " + getName() + " | Date: " + getDate()
                + " | Location: " + getLocation().toString()
                + " | Equipment: " + equipmentProvided
                + " | Info: " + getDescription();
    }
    
    @Override
    public String toFileString() {
        return "CLEANUP|" + getName() + "|" + getDate() + "|"
                + getLocationName() + "|" + getDescription() + "|" + equipmentProvided;
    }
}