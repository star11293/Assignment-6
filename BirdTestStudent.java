/*
 * Class: CMSC 203
 * Instructor: Prof. Thai
 * Description: My JUnit tests for the Bird class.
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

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class BirdTestStudent {

    private Bird animal;

    @BeforeEach
    void setUp() {
        animal = new Bird("Polly", 1, "Parrot", "Green");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Polly", animal.getName());
        assertEquals(1, animal.getAge());
        assertEquals("Parrot", animal.getSpecies());
        assertEquals("Green", animal.getColor());
    }

    @Test
    void testEqualsAndHashCode() {
        Bird same = new Bird("Polly", 1, "Parrot", "Green");
        assertEquals(animal, same);
        assertEquals(animal.hashCode(), same.hashCode());
        assertEquals(animal, animal);                       // same reference
    }

    @Test
    void testNotEquals() {
        assertNotEquals(animal, new Bird("Other", 1, "Parrot", "Green"));
        assertNotEquals(animal, new Bird("Polly", 1 + 1, "Parrot", "Green"));
        assertNotEquals(animal, new Bird("Polly", 1, "Other", "Green"));
        assertNotEquals(animal, new Bird("Polly", 1, "Parrot", "Other"));
        assertNotEquals(animal, null);
        assertNotEquals(animal, "Polly");                      // different class
    }

    @Test
    void testToString() {
        String s = animal.toString();
        assertTrue(s.contains("Bird"));
        assertTrue(s.contains("Polly"));
        assertTrue(s.contains("1"));
        assertTrue(s.contains("Parrot"));
        assertTrue(s.contains("Green"));
    }

    @Test
    void testMoveAndMakeSound() {
        // capture what gets printed
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream old = System.out;
        System.setOut(new PrintStream(out));
        animal.makeSound();
        animal.move();
        System.setOut(old);
        assertTrue(out.toString().contains("Tweet"));
        assertTrue(out.toString().contains("Polly"));
    }
}
