package baseNoStates;

import java.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Concrete State of the state pattern, for a door that remained open past the unlocked-shortly grace period
// (held open / propped). It prevents locking, unlocking, or starting another short unlock
// while open, and transitions to Locked once closed.
public class Propped extends DoorState {
  public Propped(Door door) {
    super(door);
  }
  private static final Logger logger = LoggerFactory.getLogger(Propped.class);
  @Override
  public void open() {
    logger.warn("Can't open door " + door.getId() + " because it's already open");
  }

  @Override
  public void close() {
    door.setClosed(true);
    setState(new Locked(door));
    logger.info("Closed and locked door " + door.getId());
  }

  @Override
  public void lock() {
    logger.warn("Can't lock door " + door.getId() + " because it's propped");
  }

  @Override
  public void unlock() {
    logger.warn("Can't unlock door " + door.getId() + " because it's propped");
  }

  @Override
  public void unlockShortly() { logger.warn("Can't unlock shortly door " + door.getId() + " because it's propped"); }

  @Override
  public void update(LocalDateTime now) {}

  @Override
  public String getName() {
    return States.PROPPED;
  }
}