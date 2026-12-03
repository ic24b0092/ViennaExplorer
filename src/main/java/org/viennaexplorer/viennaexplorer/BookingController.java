package org.viennaexplorer.viennaexplorer;

import javafx.fxml.FXML;

import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;


public class BookingController {
    @FXML
    private TextArea articleArea;

    @FXML
    private TextArea linkArea;

    @FXML
    private TextField roomNumberField;

    @FXML
    private TextArea commentArea;

    @FXML
    private Button bookingButton;

    public void setArticle(String title, String link) {
        articleArea.setText(title);
        linkArea.setText(link);
    }

    @FXML
    private void sendBooking() {

        String roomNumber = roomNumberField.getText();
        String link = linkArea.getText();
        String comment = commentArea.getText();

        if (roomNumber.trim().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Please enter your room number. ");
            alert.showAndWait();
            return;
        }

        if (link.trim().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Please Select an article. ");
            alert.showAndWait();
            return;
        }

        GuestBooking booking = new GuestBooking(link, roomNumber, comment);
        BookingClient client = new BookingClient();

        Thread thread = new Thread(() -> {
            client.sendBooking(booking);

        });
        thread.start();


    }
}
