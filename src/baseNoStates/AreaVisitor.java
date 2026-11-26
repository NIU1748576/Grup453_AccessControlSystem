package baseNoStates;

// Visitor interface for operations that traverse the Area hierarchy (Space and Partition).
// Separating tree traversals into visitors keeps Area, Space, and Partition cohesive and makes
// it possible to add new tree operations without modifying the tree classes.
public interface AreaVisitor {
  void visitSpace(Space space);
  void visitPartition(Partition partition);
}
