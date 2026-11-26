package baseNoStates;

import java.time.Duration;
import java.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Concrete State of the state pattern, representing a door that is unlocked and can be opened or closed freely.
// It allows locking only when the door is closed, ignores redundant unlock/unlockShortly requests.
public class UnlockedShortly extends DoorState {
  private final LocalDateTime timeSinceUnlockedShortly;
  public static final int LOCK_TIMER = 10; // seconds the door will stay unlocked shortly
  private static final Logger logger = LoggerFactory.getLogger(UnlockedShortly.class);

  public UnlockedShortly(Door door) {
    super(door);
    this.timeSinceUnlockedShortly = LocalDateTime.now();
  }

  @Override
  public void open() {
    if (door.isClosed()) {
      door.setClosed(false);
      logger.info("Opened door " + door.getId());
    } else {
      logger.warn("Can't open door " + door.getId() + " because it's already open");
    }
  }

  @Override
  public void close() {
    if (door.isClosed()) {
      logger.warn("Can't close door " + door.getId() + " because it's already closed");
    } else {
      door.setClosed(true);
      logger.info("Closed door " + door.getId());
    }
  }

  @Override
  public void lock() {
    logger.warn("Can't lock door " + door.getId() + " while unlocked shortly");
  }

  @Override
  public void unlock() {
    logger.warn("Can't unlock door " + door.getId() + " because it's already unlocked");
  }

  @Override
  public void unlockShortly() { logger.warn("Can't unlock shortly door " + door.getId() + " because it's already unlocked"); }

  @Override
  public void update(LocalDateTime now) {
    // Called by Clock via notifyObservers().
    // Looks the duration the door has been unlocked shortly and if it's 10 seconds or more,
    // it sets the door to locked or propped and deletes the observer.
    if (Duration.between(timeSinceUnlockedShortly, now).compareTo(Duration.ofSeconds(LOCK_TIMER)) >= 0) {
      Clock.getInstance().deleteObserver(door);

      if (door.isClosed()) {
        setState(new Locked(door));
        logger.warn("Door " + door.getId() +  " has been locked");
      } else {
        setState(new Propped(door));
        logger.warn("Door " + door.getId() +  " has been propped");
      }
    }
  }

  @Override
  public String getName() {
    return States.UNLOCKED_SHORTLY;
  }
}