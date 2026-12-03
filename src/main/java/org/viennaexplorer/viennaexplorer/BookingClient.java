package org.viennaexplorer.viennaexplorer;

import java.io.IOException;
import java.net.Socket;
import java.io.OutputStream;

public class BookingClient {
    public boolean sendBooking(GuestBooking booking) {

        try (Socket client = new Socket("localhost", 4711)) {
            System.out.println("Connected to server. ");


            OutputStream out = client.getOutputStream();

            String message = booking.toString();
            byte[] data = message.getBytes();

            out.write(data);
            System.out.println("Booking sent. ");


        } catch (IOException e) {
            System.out.println("Connection error: " + e.getMessage());
            return false;

        }

        return true;

    }
}

