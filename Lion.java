/*
 * Class: CMSC 203
 * Instructor: Prof. Thai
 * Description: A circus lion. Implements the Animal interface.
 * Due: 12/12/2026
 * Platform/Compiler: Eclipse, Java (JDK 25)
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Akene Crosse
 */

import java.util.Objects;

public class Lion implements Animal {
    // Instance variables
    private String name;
    private int age;
    private String species;
    private String color;

    // Constructor
    public Lion(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    /** Prints how the lion moves. */
    @Override
    public void move() {
        System.out.println(name + " jumps through the ring of fire.");
    }

    /** Prints the sound the lion makes. */
    @Override
    public void makeSound() {
        System.out.println(name + " says: Roar!");
    }

    /** @return the lion's name */
    @Override
    public String getName() {
        return name;
    }

    /** @return the lion's age */
    @Override
    public int getAge() {
        return age;
    }

    /** @return the species */
    public String getSpecies() {
        return species;
    }

    /** @return the color */
    public String getColor() {
        return color;
    }

    /**
     * Two lions are equal if the name, age, species and color all match.
     *
     * @param obj the object to compare to
     * @return true if they're logically the same
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {                                   // same reference
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {   // null or different class
            return false;
        }
        Lion other = (Lion) obj;                                 // compare fields
        return age == other.age
                && Objects.equals(name, other.name)
                && Objects.equals(species, other.species)
                && Objects.equals(color, other.color);
    }

    /** @return hash code based on the same fields as equals */
    @Override
    public int hashCode() {
        return Objects.hash(name, age, species, color);
    }

    /** @return the lion's info, one field per line */
    @Override
    public String toString() {
        return String.format("Type: Lion\nName: %s\nAge: %d\nSpecies: %s\nColor: %s",
                name, age, species, color);
    }
}
