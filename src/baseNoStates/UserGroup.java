package baseNoStates;

import java.util.ArrayList;

// Represents a group of users sharing common privileges and access rules.
// Instead of hardcoding permissions, schedules, or restrictions for every single user individually,
// we use this class to assign rules to an entire group at once, and then we assign users to the groups.
public class UserGroup {
    private final String name;
    private final ArrayList<User> users = new ArrayList<>(); // List of user objects belonging to this group

    public UserGroup(ArrayList<String> userList, String name) {
        for(String id : userList)
        {
            User user = DirectoryUsers.getInstance().findUserByCredential(id);
            if (!users.contains(user)) {
                users.add(user);
            }
        }
        this.name = name;
    }

    public User findUserByCredential(String credential)
    {
        for (User user : users) {
            if (user.getCredential().equals(credential)) {
                return user;
            }
        }
        return null;
    }

    public String getName() { return name;}

    public ArrayList<String> getUsers() {
        ArrayList<String> out = new ArrayList<>();
        for(User u : users){
            out.add(u.getName());
        }
        return out;
    }
}
