package baseNoStates;

import java.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Concrete State of the state pattern, representing a door that is unlocked and can be opened or closed freely.
// It allows locking only when the door is closed, ignores redundant unlock/unlockShortly requests.
public class Unlocked extends DoorState {
  public Unlocked(Door door) {super(door);}
  private static final Logger logger = LoggerFactory.getLogger(Unlocked.class);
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
    if (door.isClosed()) {
      logger.info("Locked door " + door.getId());
      setState(new Locked(door));
    } else {
      logger.warn("Can't lock door " + door.getId() + " because it's open");
    }
  }

  @Override
  public void unlock() {
    logger.warn("Can't unlock door " + door.getId() + " because it's already unlocked");
  }

  @Override
  public void unlockShortly() {
    logger.warn("Can't unlock shortly door " + door.getId() + " because it's already unlocked");
  }

  @Override
  public void update(LocalDateTime now) {}

  @Override
  public String getName() {
    return States.UNLOCKED;
  }
}