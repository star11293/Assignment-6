/*
 * Class: CMSC 203
 * Instructor: Prof. Thai
 * Description: My JUnit tests for CircusDriverApp. Tests the ticket price
 *     calculation and runs the menu with fake keyboard input.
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

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

public class CircusDriverAppTestStudent {

    // runs main() with the given input and returns everything it printed
    private String runApp(String input) {
        InputStream oldIn = System.in;
        PrintStream oldOut = System.out;
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        System.setOut(new PrintStream(out));
        try {
            CircusDriverApp.main(new String[0]);
        } finally {
            System.setIn(oldIn);
            System.setOut(oldOut);
        }
        return out.toString();
    }

    @Test
    void testCalculateTicketPriceAdultWeekend() {
        // no discounts at all
        assertEquals(100.0, CircusDriverApp.calculateTicketPrice(50, 0, 0, 1.0, 0, 2), 0.001);
    }

    @Test
    void testCalculateTicketPriceAllDiscounts() {
        // weekday 10% + child 10% + upper level 5% = 25% off
        assertEquals(37.5, CircusDriverApp.calculateTicketPrice(50, 0.10, 0.10, 1.0, 0.05, 1), 0.001);
    }

    @Test
    void testCalculateTicketPriceTLevel() {
        // T-level doubles it, senior 5% off: 40 * 2 * 0.95 = 76
        assertEquals(76.0, CircusDriverApp.calculateTicketPrice(40, 0, 0.05, 2.0, 0, 1), 0.001);
    }

    @Test
    void testInvalidMenuInputThenExit() {
        String output = runApp("abc\n99\n11\n");
        assertTrue(output.contains("Invalid input"));          // letters
        assertTrue(output.contains("Invalid option"));         // out of range
        assertTrue(output.contains("Goodbye"));
        assertTrue(output.contains("Programmer: Akene Crosse"));
    }

    @Test
    void testAddAnimalAndSearch() {
        String output = runApp("1\n1\nBuddy\n5\nLabrador\nBrown\n10\nbuddy\n11\n");
        assertTrue(output.contains("Buddy says: Woof"));
        assertTrue(output.contains("Animal found"));
    }

    @Test
    void testTwoTicketGroups() {
        // group 1: Monday, child, T-level, 3 tickets = 50 * 2 * 0.8 * 3 = 240
        // group 2: Saturday, adult, upper level, 2 tickets = 50 * 0.95 * 2 = 95
        String output = runApp("4\n50\n1\n1\n2\n3\ny\n6\n3\n3\n2\nn\n11\n");
        assertTrue(output.contains("Regular ticket price: $50.00"));
        assertTrue(output.contains("3 child ticket(s), T-level seat, on MONDAY: $240.00"));
        assertTrue(output.contains("2 adult ticket(s), upper level seat, on SATURDAY: $95.00"));
        assertTrue(output.contains("Final Total Amount: $335.00"));
    }

    @Test
    void testInvalidTicketChoices() {
        // bad day (9), bad customer type (7), bad seat (5) all get rejected
        String output = runApp("4\n20\n9\n1\n7\n1\n3\n5\n1\n3\n1\n1\nn\n11\n");
        assertTrue(output.contains("Invalid choice. Please select a valid day."));
        assertTrue(output.contains("Invalid customer type"));
        assertTrue(output.contains("Invalid seat location"));
        assertTrue(output.contains("Final Total Amount: $18.00"));   // 20 * 0.9
    }
}
