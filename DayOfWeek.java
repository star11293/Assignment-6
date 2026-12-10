/*
 * Class: CMSC 203
 * Instructor: Prof. Thai
 * Description: Enum for the days of the week and the ticket discount for each
 *     day. Weekdays get 10% off, weekends get no discount.
 * Due: 12/12/2026
 * Platform/Compiler: Eclipse, Java (JDK 25)
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Akene Crosse
 */

//Each day has a specific discount rate associated with it.
//Weekdays have 10% discount, weekends have no discount
public enum DayOfWeek {
    MONDAY(0.10),
    TUESDAY(0.10),
    WEDNESDAY(0.10),
    THURSDAY(0.10),
    FRIDAY(0.10),
    SATURDAY(0.0),
    SUNDAY(0.0);

    private final double discount; // instance variable

    //Constructor for the DayOfWeek enum
    DayOfWeek(double discount) {
        this.discount = discount;
    }

    //Public method provides access to the discount value associated with a specific enum constant.
    public double getDiscount() {
        return discount;
    }
}
