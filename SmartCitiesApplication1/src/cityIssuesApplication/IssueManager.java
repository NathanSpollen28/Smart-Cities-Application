/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cityIssuesApplication;
import java.util.ArrayList;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 *
 * @author Nathan Spollen
 */
public class IssueManager { 
    private ArrayList<Issue> issueHolder = new ArrayList<>();
    private int idCounter = 1;
    public IssueManager() {
        loadFromFile(); //calling the stored data 
    }
    public void addIssue(Issue newIssue) {
       issueHolder.add(newIssue);
       saveToFile();
    }
    //method to save the data inside the array list
    public void saveToFile() {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter("issues.txt"));
            for (Issue i : issueHolder) {
                writer.println(i.toFileString());
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }
    public void deleteIssue(int id) {
        for (Issue i : issueHolder) {
            if (i.getId() == id) {
                issueHolder.remove(i);
                break; // exiting the loop as to not create errors 
            }
        }
        saveToFile();
    }
    
   // getting the issue holder as thats where all the deatails are stored 
    public ArrayList<Issue> getIssueHolder() {
        return issueHolder;
    }
    

    public int getIdCounter() {
        return idCounter;
    }
    
    public String displayAllIssues() {
    String result = "";

    for (Issue i : issueHolder) {
        result = result + i.displayDetails() + "\n\n";
        
    }
    

    
   

    return result;
}
    public int getNextId() { // the id counter starting at one then with each issue added 1 gets added to the id counter to ensure all issues havea singular id 
        int current = idCounter;  
        idCounter = idCounter + 1;
        return current;          
    }
    // this reads the data from the file
    public void loadFromFile() {
    try {
        Scanner reader = new Scanner(new File("issues.txt"));
        while (reader.hasNextLine()) {
            String[] parts = reader.nextLine().split(",");

            String type = parts[0];
            int id = Integer.parseInt(parts[1]);
            String name = parts[2];
            String date = parts[3];
            String location = parts[4];
            boolean resolved = Boolean.parseBoolean(parts[5]);
            String description = parts[6];
            int code = Integer.parseInt(parts[7]);
            String extraType = parts[8];

            if (type.equals("Road")) {
                issueHolder.add(new RoadIssue(id, name, date, location, resolved, description, code, extraType));
            } else {
                issueHolder.add(new UrbanIssue(id, name, date, location, resolved, description, code, extraType));
            }

            if (id >= idCounter) {
                idCounter = id + 1;
            }
        }
        reader.close();
    } catch (FileNotFoundException e) {
        System.out.println("No saved file yet, starting empty.");
    }
}


    
       
    
}
    


