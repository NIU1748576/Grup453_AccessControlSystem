package baseNoStates;

import baseNoStates.requests.RequestReader;
import org.json.JSONObject;
import java.time.LocalDateTime;

public class Door implements ClockObserver {
  // Class meant to represent a physical door connecting two spaces.
// Users with certain permissions can interact with it in a variety of ways (open, close, lock, unlock, etc.)
// We use this class as the "Observer" of the observer design pattern, because that way we can have an external
// object change periodically to know if the door has been unlocked shortly at least 10 seconds to lock it again.
// It also has the "Context" role in the state pattern.
  private final String id;
  private boolean closed;
  private DoorState state;
  private final Space fromSpace;
  private final Space toSpace;

  public Door(String id, Space fromSpace, Space toSpace) {
    //Class constructor.
// Initializes the door and registers it with the destination space.
    this.id = id;
    this.closed = true;
    this.state = new Unlocked(this);
    this.fromSpace = fromSpace;
    this.toSpace = toSpace;
    if (toSpace != null) {
      toSpace.addDoorGivingAccess(this);
    }
  }
  // Spaces need to know their incoming doors to realize what
// space they lead to.

  //Prebuilt method
  public void processRequest(RequestReader request) {
    // it is the Door that process the request because the door has and knows
    // its state, and if closed or open
    if (request.isAuthorized()) {
      String action = request.getAction();
      doAction(action);
    } else {
      System.out.println("not authorized");
    }
    request.setDoorStateName(getStateName());
  }

  public void setState(DoorState state) {
    this.state = state;
  }

  public void setClosed(boolean closed) {
    this.closed = closed;
  }

  public boolean isClosed() {
    return closed;
  }

  public String getId() {
    return id;
  }

  public Space getFromSpace() {
    //Returns the space the door is in (door is currently monodirectional).
    return fromSpace;
  }

  public Space getToSpace() {
    //Returns the space the door connects to (door is currently monodirectional).
    return toSpace;
  }

  public DoorState getState() {
    return state;
  }

  // Executes a specific door action (OPEN, CLOSE, LOCK, UNLOCK or UNLOCK_SHORTLY)
  public void doAction(String action) {
    switch (action) {
      case Actions.OPEN:
        state.open(); break;
      case Actions.CLOSE:
        state.close(); break;
      case Actions.LOCK:
        state.lock(); break;
      case Actions.UNLOCK:
        state.unlock(); break;
      case Actions.UNLOCK_SHORTLY:
        state.unlockShortly(); break;
      default:
        assert false : "Unknown action " + action;
    }
  }

  public String getStateName() {
    return state.getName();
  }

  public JSONObject toJson() {
    JSONObject json = new JSONObject();
    json.put("id", id);
    json.put("state", getStateName());
    json.put("closed", closed);
    return json;
  }

  @Override
  public String toString() {
    return "Door{"
        + ", id='" + id + '\''
        + ", closed=" + closed
        + ", state=" + getStateName()
        + "}";
  }

  @Override
  public synchronized void update(LocalDateTime now) {
    state.update(now);
  }
}