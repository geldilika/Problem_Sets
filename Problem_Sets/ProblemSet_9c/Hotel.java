package ProblemSet_9c;

import java.util.ArrayList;
import java.util.List;

public class Hotel {
    private String name;
    private List<IGuest> guests;

    public Hotel(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Hotel name cannot be null or empty.");
        }
        this.name = name;
        this.guests = new ArrayList<>();
    }

    public void addGuest(IGuest guest) {
        if (guests == null) {
            throw new IllegalArgumentException("Cannot add a null guest");
        } else {
            guests.add(guest);
        }
    }

    public String printGuestList() {
        StringBuilder guestList = new StringBuilder();
        guestList.append(name + " Hotel\n");
        guestList.append("Guest List:\n");

        if (guests == null) {
            guestList.append("No guests currently.\n");
        } else {
            for (int i = 0; i < guests.size(); i++) {
                guestList.append(guests.get(i).toString() + "\n");
            }
        }

        return guestList.toString();
    }
    
}
