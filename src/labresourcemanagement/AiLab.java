/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labresourcemanagement;

/**
 *
 * @author AL
 */
//lab type
public class AiLab extends LabSessions{

    public AiLab(String name) {
        super(name);
    }

    @Override
    public void sessionCreate() {
        System.out.println("Ai Lab Session " + name + " max capacity= " + capacity);
    }
    
}
