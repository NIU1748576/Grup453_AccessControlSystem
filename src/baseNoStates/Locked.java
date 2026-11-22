package baseNoStates;

import java.time.LocalDateTime;

public class Locked extends DoorState {

  public Locked(Door door) {
    super(door);
  }

  @Override
  public void open() {
    System.out.println("Can't open door " + door.getId() + " because it's locked");
  }

  @Override
  public void close() {
    System.out.println("Can't close door " + door.getId() + " because it's already closed");
  }

  @Override
  public void lock() {
    System.out.println("Can't lock door " + door.getId() + " because it's already locked");
  }

  @Override
  public void unlock() {
    if (door.isClosed()) {
      setState(new Unlocked(door));
    } else {
      System.out.println("Can't unlock door " + door.getId() + " because it's open");
    }
  }

  @Override
  public void unlockShortly() {
    if (door.isClosed()) {
      setState(new UnlockedShortly(door));
      Clock.getInstance().addObserver(door);
    } else {
      System.out.println("Can't unlock shortly door " + door.getId() + " because it's open");
    }
  }

  @Override
  public void update(LocalDateTime now) {}

  @Override
  public String getName() {
    return States.LOCKED;
  }
}