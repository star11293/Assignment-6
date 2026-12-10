/*
 * Class: CMSC 203
 * Instructor: Prof. Thai
 * Description: Custom exception thrown when the user types something that
 *     isn't a number where a number is expected.
 * Due: 12/12/2026
 * Platform/Compiler: Eclipse, Java (JDK 25)
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Akene Crosse
 */

import java.util.InputMismatchException;

// Custom exception class for input mismatches
public class CustomInputMismatchException extends InputMismatchException {

    private static final long serialVersionUID = 1L;

    /**
     * Creates the exception with a message to show the user.
     *
     * @param message the error message
     */
    public CustomInputMismatchException(String message) {
        super(message);
    }
}
