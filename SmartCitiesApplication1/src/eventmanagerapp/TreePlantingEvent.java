/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eventmanagerapp;

/**
 *
 * @author Oran King
 */
public class TreePlantingEvent extends CommunityEvent {
    
    //subclass for TreePlanting
    private int targetSaplingsCount;
    
    //default constructor
    public TreePlantingEvent(){
    super();
    this.targetSaplingsCount = 50;
    }
    
   
    public TreePlantingEvent(String name, String date, String location, String description, int targetSaplingsCount) {
        super(name, date, location, description);
        this.targetSaplingsCount = targetSaplingsCount;
    }
    
    // Overloaded constructor
    public TreePlantingEvent(String name, String date, Location location, String description, int targetSaplingsCount) {
        super(name, date, location, description);
        this.targetSaplingsCount = targetSaplingsCount;
    }
    
    // Getter and Setter with code to prevent negative sapling counts)
    public int getTargetSaplingsCount() {
        return targetSaplingsCount;
    }

    public void setTargetSaplingsCount(int targetSaplingsCount) {
        if (targetSaplingsCount >= 0) {
            this.targetSaplingsCount = targetSaplingsCount;
        }
    }
    
    @Override
    public String getEventDetails() {
        return "[Tree Planting] " + getName() + " | Date: " + getDate()
                + " | Location: " + getLocation().toString()
                + " | Target Saplings: " + targetSaplingsCount
                + " | Info: " + getDescription();
    }
    
    @Override
    public String toFileString() {
        return "TREE|" + getName() + "|" + getDate() + "|"
                + getLocationName() + "|" + getDescription() + "|" + targetSaplingsCount;
    }
}
