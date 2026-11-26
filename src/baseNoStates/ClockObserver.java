package baseNoStates;

import java.time.LocalDateTime;

// Observer interface of the Observer pattern.
// Doors that need to be automatically re-locked after a short unlock
// implement this interface so the Clock can notify them every second.
public interface ClockObserver {
  void update(LocalDateTime now);
}
