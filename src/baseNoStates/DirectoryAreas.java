package baseNoStates;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.ArrayList;
import java.util.Arrays;

// Singleton class. Class designated to create the Area tree with the partition 'building' as its root.
// Creates all spaces, partitions and doors.
// Manages the composite structure.
public final class DirectoryAreas {
  private static final DirectoryAreas instance = new DirectoryAreas();
  private Area rootArea;
  private ArrayList<Door> allDoors;  //Stores the doors created in the makeArea method.
  private final Logger logger = LoggerFactory.getLogger(DirectoryAreas.class);

  private DirectoryAreas() { logger.debug("Creating instance of DirectoryAreas");}

  public static DirectoryAreas getInstance() { return instance; }

  public void makeArea() { // Creates the area tree, including the doors
    logger.debug("Initializing area tree and doors");
    // PARTITIONS
    Partition building = new Partition("building", "",null);
    Partition basement = new Partition("basement", "",building);
    Partition groundFloor = new Partition("ground_floor", "",building);
    Partition floor1 = new Partition("floor1", "",building);
    building.addChild(basement);
    building.addChild(groundFloor);
    building.addChild(floor1);

    // SPACES
    Space parking = new Space("parking", "",basement);
    Space hall = new Space("hall", "",groundFloor);
    Space room1 = new Space("room1", "",groundFloor);
    Space room2 = new Space("room2", "",groundFloor);
    Space room3 = new Space("room3", "",floor1);
    Space corridor = new Space("corridor", "",floor1);
    Space it = new Space("IT", "",floor1);
    Space stairs = new Space("stairs", "",building);
    Space exterior = new Space("exterior", "",building);
    basement.addChild(parking);
    groundFloor.addChild(hall);
    groundFloor.addChild(room1);
    groundFloor.addChild(room2);
    floor1.addChild(room3);
    floor1.addChild(corridor);
    floor1.addChild(it);
    building.addChild(stairs);
    building.addChild(exterior);

    // DOORS
    // parking
    Door d1 = new Door("D1", exterior, parking);
    Door d2 = new Door("D2", stairs, parking);

    // ground_floor
    Door d3 = new Door("D3", exterior, hall);
    Door d4 = new Door("D4", stairs, hall);
    Door d5 = new Door("D5", room1, hall);
    Door d6 = new Door("D6", room2, hall);

    // floor1
    Door d7 = new Door("D7", stairs, corridor);
    Door d8 = new Door("D8", room3, corridor);
    Door d9 = new Door("D9", it, corridor);

    allDoors = new ArrayList<>(Arrays.asList(d1, d2, d3, d4, d5, d6, d7, d8, d9));
    rootArea = building;
  }

  public Area findAreaById(String id) {
    if (rootArea == null) {
      return null;
    }
    FindAreaByIdVisitor visitor = new FindAreaByIdVisitor(id);
    rootArea.acceptVisitor(visitor);
    return visitor.getFoundArea();
  }

  public Door findDoorById(String id) {
    for (Door allDoor : allDoors) {
      if (allDoor.getId().equals(id)) {
        return allDoor;
      }
    }
    logger.warn("door with id " + id + " not found");
    return null;
  }

  // this is needed by RequestRefresh
  public ArrayList<Door> getAllDoors() {
    logger.debug("" + allDoors);
    return allDoors;
  }
}
