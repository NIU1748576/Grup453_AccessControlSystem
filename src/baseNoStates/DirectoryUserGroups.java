package baseNoStates;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Singleton class. Utility class designated to instantiate and manage all user groups (employees, managers, admin and blank)
// that classify users and dictate privileges.
public final class DirectoryUserGroups {
    private ArrayList<UserGroup> userGroups;
    private static final DirectoryUserGroups instance = new DirectoryUserGroups();
    private final Logger logger = LoggerFactory.getLogger(DirectoryUserGroups.class);

    private DirectoryUserGroups() { logger.debug("Creating instance of DirectoryUserGroups"); }

    public static DirectoryUserGroups getInstance() { return instance; }

    public void makeUserGroups() {
        logger.debug("Initializing user groups");
        UserGroup blank = new UserGroup(new ArrayList<>(Arrays.asList("12345","77532")), "blank");
        UserGroup employees = new UserGroup(new ArrayList<>(Arrays.asList("74984","43295")), "employees");
        UserGroup managers = new UserGroup(new ArrayList<>(Arrays.asList("95783","05827")), "managers");
        UserGroup admin = new UserGroup(new ArrayList<>(List.of("11343")), "admin");

        userGroups = new ArrayList<>(Arrays.asList(blank,employees,managers,admin));
    }

    public ArrayList<UserGroup> getUserGroups() {
        return userGroups;
    }
}
