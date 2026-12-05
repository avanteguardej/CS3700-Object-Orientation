
/*
 * Joyce Keizer
 * CS 3700 - Object Orientation
 * Module 8 Assignment
 * Composition, Static Variables, and Static Methods
 */

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class DateOfBirth {

    // Stores the student's date of birth.
    private final LocalDate birthDate;

    // Constructor initializes the date of birth.
    public DateOfBirth(int month, int day, int year) {

        this.birthDate = LocalDate.of(year, month, day);

        if (birthDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                "Date of birth cannot be in the future."
            );
        }
    }

    // Returns the student's date of birth.
    public LocalDate getBirthDate() {
        return birthDate;
    }

    // Calculates the student's current age.
    public int calculateAge() {
        return Period.between(
            birthDate, LocalDate.now()
        ).getYears();
    }

    // Returns the date of birth in a readable format.
    public String getFormattedDate() {
        DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("MM/dd/yyyy");

        return birthDate.format(formatter);
    }
}

