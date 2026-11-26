package baseNoStates;

import java.time.LocalDateTime;

// Abstract class that plays the role of the "State" in the State design pattern.
// Each concrete subclass (Locked, Unlocked, UnlockedShortly, Propped)
// represents one possible mode of a Door and implements the behaviour
// that corresponds to that mode.
public abstract class DoorState {
  protected final Door door;

  public DoorState(Door door) {
    this.door = door;
  }
  public abstract void open();
  public abstract void close();
  public abstract void lock();
  public abstract void unlock();
  public abstract void unlockShortly();
  public abstract void update(LocalDateTime now);
  public abstract String getName();

  protected void setState(DoorState newState) {
    door.setState(newState);
  }
}