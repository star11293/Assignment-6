/*
 * Class: CMSC 203
 * Instructor: Prof. Thai
 * Description: My JUnit tests for the TicketingOffice class.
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

public class TicketingOfficeTestStudent {

    private TicketingOffice building;

    @BeforeEach
    void setUp() {
        building = new TicketingOffice("Purple", 80.5, 40.25);
    }

    @Test
    void testConstructor() {
        assertEquals("Purple", building.getColor());
        assertEquals(80.5, building.getLength(), 0.001);
        assertEquals(40.25, building.getWidth(), 0.001);
        assertEquals("Ticketing Office", building.getBuildingType());
        assertTrue(building instanceof Building);
    }

    @Test
    void testSetSize() {
        building.setSize(10.0, 5.0);
        assertEquals(10.0, building.getLength(), 0.001);
        assertEquals(5.0, building.getWidth(), 0.001);
    }

    @Test
    void testSetSizeZero() {
        building.setSize(0, 0);   // boundary case
        assertEquals(0.0, building.getLength(), 0.001);
        assertEquals(0.0, building.getWidth(), 0.001);
    }

    @Test
    void testSetColorAndType() {
        building.setColor("Orange");
        building.setBuildingType("Storage");
        assertEquals("Orange", building.getColor());
        assertEquals("Storage", building.getBuildingType());
    }

    @Test
    void testToString() {
        assertEquals("Building Type: Ticketing Office\nColor: Purple\nLength: 80.5\nWidth: 40.3", building.toString());
    }
}
