/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package recyclingtrackeraa;
import java.util.ArrayList;


/**
 *
 * @author Home-PC
 */
public interface RecyclingOperations {
    
    // adds new recycling record
    void addRecord(RecyclingRecord record);
    
    // returns all recycling records
    ArrayList<RecyclingRecord>getAllRecords();
    
    // searches for recycling records with ID
    RecyclingRecord searchRecord(int recordId);
    
    // deletes recycling record
    boolean deleteRecord(int recordId);
    
    // calculates the total weight
    double CalculateTotalWeight();
    
    
}
