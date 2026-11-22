package baseNoStates;

import java.time.LocalDateTime;

public class Propped extends DoorState {
  public Propped(Door door) {
    super(door);
  }

  @Override
  public void open() {
    System.out.println("Can't open door " + door.getId() + " because it's already open");
  }

  @Override
  public void close() {
    door.setClosed(true);
    setState(new Locked(door));
  }

  @Override
  public void lock() {
    System.out.println("Can't lock door " + door.getId() + " because it's open");
  }

  @Override
  public void unlock() {
    System.out.println("Can't unlock door " + door.getId() + " because it's open");
  }

  @Override
  public void unlockShortly() {
    System.out.println("Can't unlock shortly door " + door.getId()
        + " because it's already unlocked or open/propped");
  }

  @Override
  public void update(LocalDateTime now) {}

  @Override
  public String getName() {
    return States.PROPPED;
  }
}