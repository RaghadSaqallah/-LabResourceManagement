/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labresourcemanagement;

/**
 *
 * @author AL
 */
public class ResourceRequest {

    private String stdName;
    private String stdId;
    private int period;
    private String message;
    private String requestType;

    public ResourceRequest(Builder b) {
        this.stdName = b.stdName;
        this.stdId = b.stdId;
        this.period = b.period;
        this.message = b.message;
        this.requestType = b.requestType;
    }

    public String getStdName() {
        return stdName;
    }

    public String getStdId() {
        return stdId;
    }

    public int getPeriod() {
        return period;
    }

    public String getMessage() {
        return message;
    }

    public static class Builder {

        private String stdName;
        private String stdId;
        private int period;
        private String message;
        private String requestType;
        
        
        public Builder (String id , String requestType ){  // could not make a Resource object without id and type
            this.stdId = id;
            this.requestType = requestType;
            
        }

        public Builder setStdName(String stdName) {
            this.stdName = stdName;
            return this;
        }

     

        public Builder setPeriod(int period) {
            this.period = period;
            return this;
        }

        public Builder setMessage(String message) {
            this.message = message;
            return this;
        }



        public ResourceRequest builderResourceRequest() {
            System.out.println("Student Id: " + stdId + " Name: " + stdName + " Just requset a " + requestType + " for " + period+" H" + " Message: "+ message +" . " );
            return new ResourceRequest(this);
        }

    }

}
