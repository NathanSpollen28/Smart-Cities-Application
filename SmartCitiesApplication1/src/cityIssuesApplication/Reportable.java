/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package cityIssuesApplication;

/**
 *
 * @author Nathan Spollen 
 */
public interface Reportable {
    String displayDetails(); // EACH ISSUE MUST HAVE THE DISLPY DEATILS FORMAT 
    String toFileString();  // EACH ISSUE MUST BE DISPLAYED IN THAT SAID FORMAT 
}
