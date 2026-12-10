/*
 * Class: CMSC 203
 * Instructor: Prof. Thai
 * Description: My JUnit tests for the Lion class.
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

public class LionTestStudent {

    private Lion animal;

    @BeforeEach
    void setUp() {
        animal = new Lion("Nala", 5, "Panthera leo", "Tan");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Nala", animal.getName());
        assertEquals(5, animal.getAge());
        assertEquals("Panthera leo", animal.getSpecies());
        assertEquals("Tan", animal.getColor());
    }

    @Test
    void testEqualsAndHashCode() {
        Lion same = new Lion("Nala", 5, "Panthera leo", "Tan");
        assertEquals(animal, same);
        assertEquals(animal.hashCode(), same.hashCode());
        assertEquals(animal, animal);                       // same reference
    }

    @Test
    void testNotEquals() {
        assertNotEquals(animal, new Lion("Other", 5, "Panthera leo", "Tan"));
        assertNotEquals(animal, new Lion("Nala", 5 + 1, "Panthera leo", "Tan"));
        assertNotEquals(animal, new Lion("Nala", 5, "Other", "Tan"));
        assertNotEquals(animal, new Lion("Nala", 5, "Panthera leo", "Other"));
        assertNotEquals(animal, null);
        assertNotEquals(animal, "Nala");                      // different class
    }

    @Test
    void testToString() {
        String s = animal.toString();
        assertTrue(s.contains("Lion"));
        assertTrue(s.contains("Nala"));
        assertTrue(s.contains("5"));
        assertTrue(s.contains("Panthera leo"));
        assertTrue(s.contains("Tan"));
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
        assertTrue(out.toString().contains("Roar"));
        assertTrue(out.toString().contains("Nala"));
    }
}
