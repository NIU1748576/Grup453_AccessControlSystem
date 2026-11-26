package baseNoStates;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.ArrayList;

// Singleton class. Utility class designated to create and manage all User instances in the system.
public final class DirectoryUsers {
  private final ArrayList<User> users = new ArrayList<>();  //ArrayList of all Users.
  private static final DirectoryUsers instance = new DirectoryUsers();
  private final Logger logger = LoggerFactory.getLogger(DirectoryUsers.class);

  private DirectoryUsers() { logger.debug("Creating instance of DirectoryUsers"); }

  public static DirectoryUsers getInstance() {
    return instance;
  }
  public void makeUsers() {
    logger.debug("Initializing users");
    // Instantiates all system users across different privilege tiers 
    // (blank, employees, managers, admin) and stores them in the master list.

    // users without any privilege, just to keep temporally users instead of deleting them,
    // this is to withdraw all permissions but still to keep user data to give back
    // permissions later
    users.add(new User("Bernat", "12345"));
    users.add(new User("Blai", "77532"));

    // employees :
    // Sep. 1 this year to Mar. 1 next year
    // week days 9-17h
    // just shortly unlock
    // ground floor, floor1, exterior, stairs (this, for all), that is, everywhere but the parking
    users.add(new User("Ernest", "74984"));
    users.add(new User("Eulalia", "43295"));

    // managers :
    // Sep. 1 this year to Mar. 1 next year
    // week days + saturday, 8-20h
    // all actions
    // all spaces
    users.add(new User("Manel", "95783"));
    users.add(new User("Marta", "05827"));

    // admin :
    // always=Jan. 1 this year to 2100
    // all days of the week
    // all actions
    // all spaces
    users.add(new User("Ana", "11343"));
  }

  public User findUserByCredential(String credential) {
    for (User user : users) {
      if (user.getCredential().equals(credential)) {
        return user;
      }
    }
    return null;
  }

}
