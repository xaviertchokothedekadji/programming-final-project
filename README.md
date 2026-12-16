Introduction to Programming - Final Project


Student Information

• Name: Xavier Tchokothe De Kadji

• Student ID: 2653909

Project Description

This project is a Java-based school management system developed for the Introduction to Programming final project. It models the core entities and operations of an academic institution, including:

• Address & Province: Validates Canadian postal codes (CDCDCD format) and stores student address details.

• Department: Manages academic departments with auto-incremented IDs (D01, D02, etc.) and name validation.

• Student & Gender: Tracks student profiles (S000001, etc.), handles course registrations and drops, and synchronizes enrolled courses.

• Assignment: Generates auto-incremented assignment IDs, assigns random scores based on weighted probability ranges, and calculates assignment averages.

• Course: Links departments, assignments, and registered students (C-D01-01, etc.), validates that total assignment weights equal 100%, computes weighted student averages, and displays formatted grade tables.

• Util: Provides utility methods such as formatting names into Title Case (toTitleCase).


Technologies & Tools

• Java with Maven

• Lombok for boilerplate code generation (@Getter, @Setter, @ToString, @EqualsAndHashCode)

• JUnit for unit testing user-defined methods