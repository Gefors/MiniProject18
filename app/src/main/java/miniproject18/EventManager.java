package miniproject18;

import java.util.*;

public class EventManager {
    Map<String, List<IObserver>> observers = new HashMap<>();

    public void subscribe(String eventType, IObserver observer) {
        this.observers.putIfAbsent(eventType, new ArrayList<>());
        this.observers.get(eventType).add(observer);
    }

    public void unsubscribe(String eventType, IObserver observer) {
        List<IObserver> users = observers.get(eventType);
        if (users != null) {
            users.remove(observer);
        }
    }

    public void notify(String eventType, String data) {
        List<IObserver> users = observers.get(eventType);
        if (users != null) {
            for (IObserver observer : users) {
                observer.update(data);
            }
        }
    }
}
