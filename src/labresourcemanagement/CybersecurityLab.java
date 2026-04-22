/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labresourcemanagement;

/**
 *
 * @author AL
 */
// lab type
public class CybersecurityLab extends LabSessions { 

    public CybersecurityLab(String name) {
        super(name);
    }

    @Override
    public void sessionCreate() {
        System.out.println("Cybersecurity Lab session " + name + " max capacity= " + capacity);
    }

}
