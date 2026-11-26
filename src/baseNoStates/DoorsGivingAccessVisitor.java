package baseNoStates;

import java.util.ArrayList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Visitor that traverses an Area subtree and collects all doors giving access to its spaces.
public class DoorsGivingAccessVisitor implements AreaVisitor {
  private final ArrayList<Door> doors = new ArrayList<>();
  private static final Logger logger = LoggerFactory.getLogger(DoorsGivingAccessVisitor.class);

  @Override
  public void visitSpace(Space space) {
    logger.debug("Collecting doors giving access to space");
    doors.addAll(space.getDoorsGivingAccess());
  }

  @Override
  public void visitPartition(Partition partition) {
    logger.debug("Visiting children");
    for (Area child : partition.getChildren()) {
      child.acceptVisitor(this);
    }
  }

  public ArrayList<Door> getDoors() {
    return doors;
  }
}