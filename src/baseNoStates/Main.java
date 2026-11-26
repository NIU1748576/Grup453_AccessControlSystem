package baseNoStates;

// Before executing enable assertions :
// https://se-education.org/guides/tutorials/intellijUsefulSettings.html

public class Main {
  static void main(String[] args) {
    DirectoryAreas.getInstance().makeArea(); // First we create the areas of the building
    DirectoryUsers.getInstance().makeUsers(); // Then we create the users
    DirectoryUserGroups.getInstance().makeUserGroups(); // The users are assigned to their respective groups
    new WebServer();
  }
}
