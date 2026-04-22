/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labresourcemanagement.Factory;

import labresourcemanagement.CybersecurityLab;
import labresourcemanagement.LabSessions;

/**
 *
 * @author AL
 */
// sub factory class to creat CybersecurityLab

public class CybersecurityFactory extends LabFactory{

    @Override
    public LabSessions createSession(String name) {
        return new CybersecurityLab(name);
    }
    
}
