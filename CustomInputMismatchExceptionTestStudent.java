/*
 * Class: CMSC 203
 * Instructor: Prof. Thai
 * Description: My JUnit tests for CustomInputMismatchException.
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

import java.util.InputMismatchException;

import org.junit.jupiter.api.Test;

public class CustomInputMismatchExceptionTestStudent {

    @Test
    void testMessage() {
        CustomInputMismatchException e = new CustomInputMismatchException("Bad input");
        assertEquals("Bad input", e.getMessage());
    }

    @Test
    void testIsAnInputMismatchException() {
        // so it can be caught as an InputMismatchException too
        assertTrue(new CustomInputMismatchException("x") instanceof InputMismatchException);
    }

    @Test
    void testThrowAndCatch() {
        CustomInputMismatchException thrown = assertThrows(CustomInputMismatchException.class, () -> {
            throw new CustomInputMismatchException("Please enter a number");
        });
        assertEquals("Please enter a number", thrown.getMessage());
    }
}
