package baseNoStates;

import java.util.ArrayList;

// Leaf node in the Area hierarchy representing an individual room or physical space.
// Accepts an AreaVisitor so external traversal operations can inspect its doors or include it
// in space queries without coupling Space to each operation.
public class Space extends Area {
  private final ArrayList<Door> doorsGivingAccess = new ArrayList<>();
  public Space(String id, String description, Partition parent) {
    super(id, description, parent);
  }

  public void addDoorGivingAccess(Door door) {
    doorsGivingAccess.add(door);
  }

  public ArrayList<Door> getDoorsGivingAccess() {
    return doorsGivingAccess;
  }

  @Override
  public void acceptVisitor(AreaVisitor visitor) {
    visitor.visitSpace(this);
  }
}