package org.viennaexplorer.viennaexplorer;

import java.io.IOException;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class BookingServer {

    public static void main(String[] args) {

        try (ServerSocket server = new ServerSocket(4711)) {


            while (true) {
                System.out.println("Server is waiting...");

                try (Socket client = server.accept()) {
                    System.out.println("Client connected.");

                    InputStream in = client.getInputStream();

                    byte[] data = in.readAllBytes();
                    String message = new String(data);

                    System.out.println(message);

                } catch (IOException e) {
                    System.out.println("Connection error: " + e.getMessage());

                }

            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());


        }

    }
}