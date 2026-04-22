/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package labresourcemanagement;

import labresourcemanagement.Factory.AiFactory;
import labresourcemanagement.Factory.LabFactory;

/**
 *
 * @author AL
 */
public class NewMain {

    public static void main(String[] args) {
        systemConfiguration configuration  =  systemConfiguration.getInstance();
        configuration.setLabCapacity(15);
        LabFactory factory = new AiFactory();
        AiLab lab = (AiLab) factory.createSession("AI-200");
        lab.sessionCreate();
        
        ResourceRequest request =  new ResourceRequest.Builder("123", "Book")
                .setMessage("for Raghad")
                .setPeriod(12)
                .setStdName("Raghad")
                .builderResourceRequest();
        
        
    }
    
}
