package baseNoStates;

import java.util.ArrayList;

// Composite node in the Area hierarchy that groups Spaces and/or other Partitions (such as a
// floor or the whole building). Traversal logic has been moved to Visitor implementations so
// adding new queries over the tree does not require changing Partition.
public class Partition extends Area {
  private final ArrayList<Area> children = new ArrayList<>();

  public Partition(String id, String description, Partition parent) {
    super(id, description, parent);
  }

  public void addChild(Area area) {
    children.add(area);
  }

  public ArrayList<Area> getChildren() {
    return children;
  }

  @Override
  public void acceptVisitor(AreaVisitor visitor) { visitor.visitPartition(this); }
}