/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labresourcemanagement;

import java.util.Arrays;
import java.util.List;

/**
 *
 * @author AL
 */
public class systemConfiguration {
    private int labCapacity ;
    List<String> resources;
    
    private static systemConfiguration instance;

    private systemConfiguration() {
        this.labCapacity = 20;
        resources = Arrays.asList("Book" , "Laptop" , "Robot");
    }
    
    public static systemConfiguration getInstance(){
        if(instance == null)
            instance = new  systemConfiguration();
        return instance;
    }

    public int getLabCapacity() {
        return labCapacity;
    }

    public void setLabCapacity(int labCapacity) {
        this.labCapacity = labCapacity;
    }
}
