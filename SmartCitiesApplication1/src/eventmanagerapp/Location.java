package eventmanagerapp;



/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author legoe
 */
public class Location {
    
    private String locationId;
    private String venueName;
    private String address;
    private String area;

    //constructors
    public Location() {
        this.locationId = "LOC-000";
        this.venueName = "TBD";
        this.address = "TBD";
        this.area = "General";
    }
    
    public Location(String locationId, String venueName, String address, String area){
        this.locationId = locationId;
        this.venueName = venueName;
        this.address = address;
        this.area = area;   
    }

    //geters
    public String getLocationId() {
        return locationId;
    }

    public String getVenueName() {
        return venueName;
    }

    public String getAddress() {
        return address;
    }

    public String getArea() {
        return area;
    }

    //setters
    public void setLocationId(String locationId) {
        this.locationId = locationId;
    }

    public void setVenueName(String venueName) {
        this.venueName = venueName;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setArea(String area) {
        this.area = area;
    }
    
    @Override
    public String toString() {
        return venueName + ", " + address + " (" + area + ")";
    }
    
    public String toFileString() {
        return locationId + "|" + venueName + "|" + address + "|" + area;
    }
    
     
}
