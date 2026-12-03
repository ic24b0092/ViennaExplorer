# ViennaExplorer

## About our project

ViennaExplorer is a group project for the course Object-Oriented Service Development.

Our idea is to develop an application for hotel guests who want to explore Vienna. Guests can browse articles about activities, events and places to visit and send booking requests directly to the hotel reception.

The aim is to make it easier for guests to find things to do in Vienna and support the reception staff with booking requests.

## Features

Our planned features include:

- RSS Reader with different article categories
- Guest Mode and Admin Mode
- Admin Login
- Booking requests via TCP
- Search function
- Dark Mode
- Booking confirmation
- Booking history and export
- Hotel-specific design
- Statistics dashboard
- Daredevil Mode

## Technologies

- Java
- JavaFX and FXML
- Scene Builder
- Maven
- TCP/IP
- Multithreading
- RSS
- Git and GitHub

We use IntelliJ IDEA for development.

## Getting started

1. Clone the GitHub repository.
2. Open the project in IntelliJ IDEA.
3. Load the Maven dependencies.
4. Start the application using the Launcher class.

### Guest Booking

To test the booking functionality, BookingServer needs to be started separately.

The TCP connection currently uses localhost and port 4711.

A booking request contains the article link, a room number and an optional comment. The received booking requests are displayed in the server console.

## Organisation

We organise our tasks using GitHub Issues and our project board. Each team member works on separate branches, which are later merged into the main branch.

## Project status

The project is currently in development. Some features have already been implemented and tested separately and still need to be connected.

## Team

- Brigita Kaveckaite
- Susanne Niederwimmer
- Verena Jeitler
