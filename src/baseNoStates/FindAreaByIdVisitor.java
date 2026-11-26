package baseNoStates;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Visitor that searches the Area tree for a Space or Partition matching a given id.
// Stops descending into remaining children once the target area is found.
public class FindAreaByIdVisitor implements AreaVisitor {
  private final String targetId;
  private Area foundArea;
  private static final Logger logger = LoggerFactory.getLogger(FindAreaByIdVisitor.class);

  public FindAreaByIdVisitor(String targetId) {
    this.targetId = targetId;
  }

  @Override
  public void visitSpace(Space space) {
    logger.debug("Visiting space with id: " + space.getId() + ". (Target id: " + targetId + ")");
    if (foundArea == null && space.getId().equals(targetId)) {
      foundArea = space;
      logger.debug("found target space");
    }
  }

  @Override
  public void visitPartition(Partition partition) {
    if (foundArea != null) {
      logger.debug("Skipping partition. Target area already found");
      return;
    }
    logger.debug("Visiting partition with id: " + partition.getId() + ". (Target id: " + targetId + ")");
    if (partition.getId().equals(targetId)) {
      foundArea = partition;
      logger.debug("found target partition");
      return;
    }
    logger.debug("Visiting partition's children");
    for (Area child : partition.getChildren()) {
      child.acceptVisitor(this);
      if (foundArea != null) {
        break;
      }
    }
  }

  public Area getFoundArea() {
    return foundArea;
  }
}