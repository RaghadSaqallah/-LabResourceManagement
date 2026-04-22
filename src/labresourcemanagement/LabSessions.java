/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package labresourcemanagement;

/**
 *
 * @author AL
 */
public abstract class LabSessions {
     protected String name;
     protected int capacity;

     
     
    public LabSessions(String name) {
        this.name = name;
        this.capacity = systemConfiguration.getInstance().getLabCapacity();
    }
     
    public abstract void sessionCreate();  // all labs must extends from this class 
   
    
    
}
