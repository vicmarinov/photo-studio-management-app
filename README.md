# Photo Studio Management App

A Java desktop application for managing a photography studio. It provides functionality for managing photoshoots, photographers, and client information, with support for creating, editing, deleting, searching, and tracking photoshoots.

## Screenshots

![Photoshoots Management Screen](./docs/images/PhotoshootsForm.png)

![Photographers Management Screen](./docs/images/PhotographersForm.png)

## Term Paper Documentation

This project was developed as part of a coursework assignment for the **Java GUI Programming** course of the **Mobile and Web Technologies** major at at the **[Department of Informatics](https://informatics.ue-varna.bg)** of the **[University of Economics — Varna](https://ue-varna.bg)**.

The project **term paper documentation** provides detailed information about the application's design, architecture, and implementation. A PDF version of the term paper is available in Bulgarian **[here](./docs/term-paper.pdf)**.

## Technologies

- **Java 27** – application development
- **Java Swing** – graphical user interface
- **Maven** – dependency management and build automation
- **SQLite** – database management
- **SQLite JDBC** – database connectivity
- **FlatLaf** – application look and feel

## Getting Started

### Prerequisites

- JDK 27 or later
- Apache Maven

### Installation and Execution

1. Clone the repository:

   ```bash
   git clone https://github.com/vicmarinov/photo-studio-management-app.git
   ```

2. Navigate to the project directory:

   ```bash
   cd photo-studio-management-app
   ```

3. Build and run the application:

   ```bash
   mvn clean compile exec:java
   ```

**Note:** Run the application from the project root directory to ensure that the SQLite database ([`database.sqlite`](./database.sqlite)) is found correctly.