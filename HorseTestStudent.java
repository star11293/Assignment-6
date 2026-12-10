/*
 * Class: CMSC 203
 * Instructor: Prof. Thai
 * Description: My JUnit tests for the Horse class.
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

public class HorseTestStudent {

    private Horse animal;

    @BeforeEach
    void setUp() {
        animal = new Horse("Thunder", 7, "Arabian", "Black");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Thunder", animal.getName());
        assertEquals(7, animal.getAge());
        assertEquals("Arabian", animal.getSpecies());
        assertEquals("Black", animal.getColor());
    }

    @Test
    void testEqualsAndHashCode() {
        Horse same = new Horse("Thunder", 7, "Arabian", "Black");
        assertEquals(animal, same);
        assertEquals(animal.hashCode(), same.hashCode());
        assertEquals(animal, animal);                       // same reference
    }

    @Test
    void testNotEquals() {
        assertNotEquals(animal, new Horse("Other", 7, "Arabian", "Black"));
        assertNotEquals(animal, new Horse("Thunder", 7 + 1, "Arabian", "Black"));
        assertNotEquals(animal, new Horse("Thunder", 7, "Other", "Black"));
        assertNotEquals(animal, new Horse("Thunder", 7, "Arabian", "Other"));
        assertNotEquals(animal, null);
        assertNotEquals(animal, "Thunder");                      // different class
    }

    @Test
    void testToString() {
        String s = animal.toString();
        assertTrue(s.contains("Horse"));
        assertTrue(s.contains("Thunder"));
        assertTrue(s.contains("7"));
        assertTrue(s.contains("Arabian"));
        assertTrue(s.contains("Black"));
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
        assertTrue(out.toString().contains("Neigh"));
        assertTrue(out.toString().contains("Thunder"));
    }
}
