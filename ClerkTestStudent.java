/*
 * Class: CMSC 203
 * Instructor: Prof. Thai
 * Description: My JUnit tests for the Clerk class.
 * Due: 12/12/2026
 * Platform/Compiler: Eclipse, Java (JDK 25)
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Akene Crosse
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ClerkTestStudent {

    private Clerk person;

    @BeforeEach
    void setUp() {
        person = new Clerk("Maria Lopez", 28, 4, "Juggler");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Maria Lopez", person.getName());
        assertEquals(28, person.getAge());
        assertEquals(4, person.getYearsWorked());
        assertEquals("Juggler", person.getJob());
    }

    @Test
    void testIsAPerson() {
        assertTrue(person instanceof Person);   // inheritance check
    }

    @Test
    void testToString() {
        assertEquals("Name: Maria Lopez\nAge: 28\nYears Worked: 4\nJob: Juggler", person.toString());
    }

    @Test
    void testZeroYearsWorked() {
        // brand new employee - boundary case
        Clerk newHire = new Clerk("Sam Lee", 18, 0, "Trainee");
        assertEquals(0, newHire.getYearsWorked());
        assertTrue(newHire.toString().contains("Years Worked: 0"));
    }
}
