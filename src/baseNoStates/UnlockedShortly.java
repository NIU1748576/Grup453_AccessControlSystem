package baseNoStates;

import java.time.Duration;
import java.time.LocalDateTime;

public class UnlockedShortly extends DoorState {
  private final LocalDateTime timeSinceUnlockedShortly;
  private static final int LOCK_TIMER = 10; // seconds

  public UnlockedShortly(Door door) {
    super(door);
    this.timeSinceUnlockedShortly = LocalDateTime.now();
  }

  @Override
  public void open() {
    if (door.isClosed()) {
      door.setClosed(false);
    } else {
      System.out.println("Can't open door " + door.getId() + " because it's already open");
    }
  }

  @Override
  public void close() {
    if (door.isClosed()) {
      System.out.println("Can't close door " + door.getId() + " because it's already closed");
    } else {
      door.setClosed(true);
    }
  }

  @Override
  public void lock() {
    System.out.println("Can't lock door " + door.getId() + " while unlocked shortly");
  }

  @Override
  public void unlock() {
    System.out.println("Can't unlock door " + door.getId() + " because it's already unlocked");
  }

  @Override
  public void unlockShortly() {
    System.out.println("Can't unlock shortly door " + door.getId()
        + " because it's already unlocked or open/propped");
  }

  @Override
  public void update(LocalDateTime now) {
    // Called by Clock via notifyObservers().
    // Looks the duration the door has been unlocked shortly and if it's 10 seconds or more,
    // it sets the door to locked or propped and deletes the observer.
    if (Duration.between(timeSinceUnlockedShortly, now).compareTo(Duration.ofSeconds(LOCK_TIMER)) >= 0) {
      Clock.getInstance().deleteObserver(door);

      if (door.isClosed()) {
        setState(new Locked(door));
      } else {
        setState(new Propped(door));
      }
    }
  }

  @Override
  public String getName() {
    return States.UNLOCKED_SHORTLY;
  }
}