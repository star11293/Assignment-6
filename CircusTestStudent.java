/*
 * Class: CMSC 203
 * Instructor: Prof. Thai
 * Description: My JUnit tests for the Circus class.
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

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CircusTestStudent {

    private Circus circus;

    @BeforeEach
    void setUp() {
        circus = new Circus();
        circus.addAnimal(new Lion("Simba", 6, "Panthera leo", "Golden"));
        circus.addAnimal(new Dog("Buddy", 5, "Labrador", "Brown"));
        circus.addAnimal(new Bird("Tweety", 2, "Canary", "Yellow"));
        circus.addAnimal(new Horse("ace", 4, "Mustang", "Brown"));   // lowercase on purpose
    }

    // runs some code and returns what it printed
    private String capture(Runnable r) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream old = System.out;
        System.setOut(new PrintStream(out));
        r.run();
        System.setOut(old);
        return out.toString();
    }

    @Test
    void testNewCircusIsEmpty() {
        Circus empty = new Circus();
        assertEquals(0, empty.getAnimals().size());
        assertEquals(0, empty.getPersons().size());
        assertEquals(0, empty.getBuildings().size());
        assertTrue(capture(empty::displayAllAnimals).contains("No animals"));
    }

    @Test
    void testAddAnimal() {
        assertEquals(4, circus.getAnimals().size());
        assertEquals("Simba", circus.getAnimals().get(0).getName());
    }

    @Test
    void testAddAndDisplayPersons() {
        circus.addPerson(new Clerk("John Brown", 35, 10, "Office Manager"));
        circus.addPerson(new Acrobatic("Alice Brown", 35, 12, "Fire Breather"));
        assertEquals(2, circus.getPersons().size());
        String printed = capture(circus::displayAllPersons);
        assertTrue(printed.contains("John Brown"));
        assertTrue(printed.contains("Fire Breather"));
    }

    @Test
    void testAddAndDisplayBuildings() {
        circus.addBuilding(new Arena("Red", 100, 50));
        circus.addBuilding(new TicketingOffice("Blue", 20, 10));
        assertEquals(2, circus.getBuildings().size());
        String printed = capture(circus::displayAllBuildings);
        assertTrue(printed.contains("Arena"));
        assertTrue(printed.contains("Ticketing Office"));
    }

    @Test
    void testSortByAge() {
        circus.sortAnimalsByAge();
        int[] expected = {2, 4, 5, 6};
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], circus.getAnimals().get(i).getAge());
        }
    }

    @Test
    void testSortByNameIgnoresCase() {
        circus.sortAnimalsByName();
        String[] expected = {"ace", "Buddy", "Simba", "Tweety"};
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], circus.getAnimals().get(i).getName());
        }
    }

    @Test
    void testSortEmptyAndSingle() {
        Circus c = new Circus();
        c.sortAnimalsByAge();                     // empty list shouldn't crash
        c.addAnimal(new Bird("Solo", 1, "Finch", "Red"));
        c.sortAnimalsByName();                    // one animal
        assertEquals("Solo", c.getAnimals().get(0).getName());
    }

    @Test
    void testSearchFound() {
        Animal found = circus.searchAnimalByName("tweety");   // different case
        assertNotNull(found);
        assertEquals("Tweety", found.getName());
    }

    @Test
    void testSearchNotFound() {
        String printed = capture(() -> assertNull(circus.searchAnimalByName("Dumbo")));
        assertTrue(printed.contains("No animal named"));
    }
}
