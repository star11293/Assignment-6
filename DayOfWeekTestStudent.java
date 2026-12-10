/*
 * Class: CMSC 203
 * Instructor: Prof. Thai
 * Description: My JUnit tests for the DayOfWeek enum.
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

import org.junit.jupiter.api.Test;

public class DayOfWeekTestStudent {

    @Test
    void testWeekdayDiscounts() {
        assertEquals(0.10, DayOfWeek.MONDAY.getDiscount(), 0.001);
        assertEquals(0.10, DayOfWeek.TUESDAY.getDiscount(), 0.001);
        assertEquals(0.10, DayOfWeek.WEDNESDAY.getDiscount(), 0.001);
        assertEquals(0.10, DayOfWeek.THURSDAY.getDiscount(), 0.001);
        assertEquals(0.10, DayOfWeek.FRIDAY.getDiscount(), 0.001);
    }

    @Test
    void testWeekendDiscounts() {
        assertEquals(0.0, DayOfWeek.SATURDAY.getDiscount(), 0.001);
        assertEquals(0.0, DayOfWeek.SUNDAY.getDiscount(), 0.001);
    }

    @Test
    void testOrderAndCount() {
        assertEquals(7, DayOfWeek.values().length);
        assertEquals(DayOfWeek.MONDAY, DayOfWeek.values()[0]);   // menu option 1
        assertEquals(DayOfWeek.SUNDAY, DayOfWeek.values()[6]);   // menu option 7
        assertEquals(DayOfWeek.FRIDAY, DayOfWeek.valueOf("FRIDAY"));
    }
}
