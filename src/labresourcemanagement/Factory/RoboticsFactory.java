
package labresourcemanagement.Factory;

import labresourcemanagement.LabSessions;
import labresourcemanagement.RoboticsLab;

/**
 *
 * @author AL
 */
// sub factory class to creat RoboticsLab
public class RoboticsFactory extends LabFactory{

    @Override
    public LabSessions createSession(String name) {
        return new RoboticsLab(name);
    }


}
