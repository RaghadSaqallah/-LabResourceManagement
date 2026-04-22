
package labresourcemanagement;

/**
 *
 * @author AL
 */

// lab type
public class RoboticsLab extends LabSessions{

    public RoboticsLab(String name) {
        super(name);
    }

    @Override
    public void sessionCreate() {
        System.out.println("Robotics Lab session " + name + " max capacity= " + capacity);
    }
    
}
