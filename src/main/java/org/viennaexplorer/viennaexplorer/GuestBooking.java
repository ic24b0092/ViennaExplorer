package org.viennaexplorer.viennaexplorer;

public class GuestBooking {

    private final String link;
    private final String roomNumber;
    private final String comment;

    public GuestBooking(String link, String roomNumber, String comment) {
        this.link = link;
        this.roomNumber = roomNumber;
        this.comment = comment;
    }

    public String getLink() {
        return link;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getComment() {
        return comment;
    }

    @Override
    public String toString() {
        return "New Booking request\n" + "Link: " + link + "\nRoom number: " + roomNumber + "\nComment: " + comment;
    }
}
