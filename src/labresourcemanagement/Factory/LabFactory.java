/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labresourcemanagement.Factory;

import labresourcemanagement.LabSessions;

/**
 *
 * @author AL
 */
// sub factory classes extends form the LabFactory so every sub calss can return its own object
public abstract class LabFactory {
    
    public abstract LabSessions createSession(String name); // return the parente so any sub work
}
