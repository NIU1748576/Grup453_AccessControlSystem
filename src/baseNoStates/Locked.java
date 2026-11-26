package baseNoStates;

import java.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Concrete State of the state pattern, representing a door that is locked and closed.
// It rejects opening, closing, or locking again, and only allows transitioning to
// Unlocked or UnlockedShortly when the door is physically closed.
// Entering UnlockedShortly also registers the door as a Clock observer so it can relock after timeout.
public class Locked extends DoorState {
  private static final Logger logger = LoggerFactory.getLogger(Locked.class);
  public Locked(Door door) {
    super(door);
  }

  @Override
  public void open() {
    logger.warn("Can't open door " + door.getId() + " because it's locked");
  }

  @Override
  public void close() {
    logger.warn("Can't close door " + door.getId() + " because it's already closed");
  }

  @Override
  public void lock() {
    logger.warn("Can't lock door " + door.getId() + " because it's already locked");
  }

  @Override
  public void unlock() {
    if (door.isClosed()) {
      setState(new Unlocked(door));
      logger.info("Door " + door.getId() +  " has been unlocked");
    } else {
      logger.warn("Can't unlock door " + door.getId() + " because it's open");
    }
  }

  @Override
  public void unlockShortly() {
    if (door.isClosed()) {
      setState(new UnlockedShortly(door));
      Clock.getInstance().addObserver(door);
      logger.info("Door " + door.getId() + " has been unlocked shortly. It will be locked automatically in " + UnlockedShortly.LOCK_TIMER + " seconds");
    } else {
      logger.warn("Can't unlock shortly door " + door.getId() + " because it's open");
    }
  }

  @Override
  public void update(LocalDateTime now) {}

  @Override
  public String getName() {
    return States.LOCKED;
  }
}