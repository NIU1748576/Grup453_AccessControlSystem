package baseNoStates;

// Abstract class representing a node in the building's area hierarchy (a Space or a Partition).
// Acts as the Component in the Composite pattern and as an Element in the Visitor pattern so
// traversal operations can be implemented outside the tree structure.
public abstract class Area {
  protected final String id;
  protected final String description;
  private final Partition parent;

  public Area(String id, String description , Partition parent) {
    this.id = id;
    this.description = description;
    this.parent = parent;
  }

  public String getId() {
    return id;
  }

  public abstract void acceptVisitor(AreaVisitor visitor);

  public Partition getParent() { return parent; }
}