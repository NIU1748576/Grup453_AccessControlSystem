package baseNoStates;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
// Represents a user of the access control system.
// Each user has unique credentials and belongs to a user group.
public class User {
  private final String name;
  private final String credential;
  private static final Logger logger = LoggerFactory.getLogger(User.class);

  public User(String name, String credential) {
    this.name = name;
    this.credential = credential;
  }

  public String getCredential() {
    return credential;
  }
  public String getName() {
    return name;
  }

  @Override
  public String toString() {
    return "User{name=" + name + ", credential=" + credential + "}";
  } //Prebuilt function

  public UserGroup getUserGroup(){
    for (UserGroup ug : DirectoryUserGroups.getInstance().getUserGroups()) {
      if (ug.findUserByCredential(credential) != null) {
        return ug;
      }
    }
    logger.warn("user with credential " + credential + " has no UserGroup associated");
    return null;
  }

  // ACCESS RESTRICTION: Validates whether the user is permitted to be in a given space. 
  // This is used when we do a request to see if the user group the user belongs is able to access this space.
  // The only restriction is for employees, that can't access to the parking area.
  public boolean canBeInSpace(Space space) {
    return !this.getUserGroup().getName().equals("employees") || !space.getId().equals("parking");
  }

  // ACTION RESTRICTION: Validates whether the user can perform a specific action on doors.
  // This is used when we do a request to see if the user group the user belongs is able to do certain action.
  // The only restriction is for employees, that can't unlock and lock doors.
  public boolean canPerformAction(String action){
    return !this.getUserGroup().getName().equals("employees") || (!action.equals(Actions.LOCK) && !action.equals(Actions.UNLOCK));
  }
}
