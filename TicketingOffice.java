/*
 * Class: CMSC 203
 * Instructor: Prof. Thai
 * Description: The ticketing office where tickets are sold. Implements Building.
 * Due: 12/12/2026
 * Platform/Compiler: Eclipse, Java (JDK 25)
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Akene Crosse
 */

public class TicketingOffice implements Building {
    //instance variables
    private String color;
    private double length;
    private double width;
    private String buildingType;

    //constructor
    public TicketingOffice(String color, double length, double width) {
        this.color = color;
        this.length = length;
        this.width = width;
        this.buildingType = "Ticketing Office";
    }

    /**
     * Changes the size of the building.
     *
     * @param length the new length
     * @param width  the new width
     */
    @Override
    public void setSize(double length, double width) {
        this.length = length;
        this.width = width;
    }

    /** @return the length */
    @Override
    public double getLength() {
        return length;
    }

    /** @return the width */
    @Override
    public double getWidth() {
        return width;
    }

    /** @param color the new color */
    @Override
    public void setColor(String color) {
        this.color = color;
    }

    /** @return the color */
    @Override
    public String getColor() {
        return color;
    }

    /** @param type the new building type */
    @Override
    public void setBuildingType(String type) {
        this.buildingType = type;
    }

    /** @return the building type */
    @Override
    public String getBuildingType() {
        return buildingType;
    }

    /** @return the building's type, color and size, one per line */
    @Override
    public String toString() {
        return String.format("Building Type: %s\nColor: %s\nLength: %.1f\nWidth: %.1f",
                buildingType, color, length, width);
    }
}
