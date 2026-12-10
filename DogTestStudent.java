/*
 * Class: CMSC 203
 * Instructor: Prof. Thai
 * Description: My JUnit tests for the Dog class.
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

public class DogTestStudent {

    private Dog animal;

    @BeforeEach
    void setUp() {
        animal = new Dog("Rex", 3, "Beagle", "White");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Rex", animal.getName());
        assertEquals(3, animal.getAge());
        assertEquals("Beagle", animal.getSpecies());
        assertEquals("White", animal.getColor());
    }

    @Test
    void testEqualsAndHashCode() {
        Dog same = new Dog("Rex", 3, "Beagle", "White");
        assertEquals(animal, same);
        assertEquals(animal.hashCode(), same.hashCode());
        assertEquals(animal, animal);                       // same reference
    }

    @Test
    void testNotEquals() {
        assertNotEquals(animal, new Dog("Other", 3, "Beagle", "White"));
        assertNotEquals(animal, new Dog("Rex", 3 + 1, "Beagle", "White"));
        assertNotEquals(animal, new Dog("Rex", 3, "Other", "White"));
        assertNotEquals(animal, new Dog("Rex", 3, "Beagle", "Other"));
        assertNotEquals(animal, null);
        assertNotEquals(animal, "Rex");                      // different class
    }

    @Test
    void testToString() {
        String s = animal.toString();
        assertTrue(s.contains("Dog"));
        assertTrue(s.contains("Rex"));
        assertTrue(s.contains("3"));
        assertTrue(s.contains("Beagle"));
        assertTrue(s.contains("White"));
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
        assertTrue(out.toString().contains("Woof"));
        assertTrue(out.toString().contains("Rex"));
    }

    @Test
    void testClone() {
        Dog copy = animal.clone();
        assertNotSame(animal, copy);       // different object
        assertEquals(animal, copy);        // same values
        assertEquals(Dog.class, copy.getClass());
    }
}
