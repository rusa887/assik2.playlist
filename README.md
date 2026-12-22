# Assignment 2 — Playlist

## 1. Project Description

This project is a simple music playlist management system written in Java. It allows users to create artists, songs and playlists. Songs can be played, liked, added, removed and moved inside a playlist. The same song can belong to different playlists and share its play and like counters. The project demonstrates encapsulation, association and aggregation in object-oriented programming.

### UML Class Diagram

![Class Diagram](docs/dia.classes.png)

## 2. Compilation and Running

Requirements: Java 17 or newer.

Compile the project:

    javac -encoding UTF-8 -d out src/*.java

Run the main program:

    java -cp out main

Run the tests:

    java -cp out labtests

### Program Output

![Main Output 1](docs/screenshots/main_1.png)

![Main Output 2](docs/screenshots/main_2.png)

### Test Results

The program passed all 12 tests.

- Normal tests: 4
- Boundary tests: 3
- Invalid tests: 4
- Array copy test: 1
- Passed: 12
- Failed: 0

![Test Results](docs/screenshots/tests.png)

## 3. Reflection

During this assignment, I learned more about classes, objects, arrays and encapsulation in Java. I also understood how different objects can be connected to each other.

The getArtist() method can return the original artist object because all its fields are final and there are no setters. This means that the artist cannot be changed after creation.

The getSongs() method must return a new array because returning the original array would allow someone to change the internal structure of the playlist.

The relationship between playlist and song is aggregation because a song can exist without a playlist. The same song object can also belong to several playlists.

One issue during development was the capitalization of class names. Java is case-sensitive, so I had to make sure that file names, class names and object types matched.

The most challenging part for me was understanding how arrays and shared objects work. I still need more practice, but this assignment helped me understand these concepts better.

## 4. AI Usage

I used ChatGPT to help write and understand the Java classes, prepare the tests, create the UML diagram and organize the README file.

I selected the artist names, music genres, song titles and playlist names myself. I also ran the program and checked the test results in IntelliJ IDEA.
