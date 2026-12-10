/*
 * Class: CMSC 203
 * Instructor: Prof. Thai
 * Description: A circus dog. Implements Animal and Cloneable so a dog can be copied.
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

public class Dog implements Animal, Cloneable {
    // Instance variables
    private String name;
    private int age;
    protected String species;
    protected String color;

    // Constructor
    public Dog(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    /** Prints how the dog moves. */
    @Override
    public void move() {
        System.out.println(name + " runs around the ring.");
    }

    /** Prints the sound the dog makes. */
    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof! Woof!");
    }

    /** @return the dog's name */
    @Override
    public String getName() {
        return name;
    }

    /** @return the dog's age */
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
     * Makes a copy of this dog. All the fields are Strings or ints,
     * so a shallow copy is fine.
     *
     * @return a new Dog with the same values
     */
    @Override
    public Dog clone() {
        try {
            return (Dog) super.clone();
        } catch (CloneNotSupportedException e) {
            // can't happen since Dog implements Cloneable
            throw new AssertionError("Dog should be cloneable", e);
        }
    }

    /**
     * Two dogs are equal if the name, age, species and color all match.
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
        Dog other = (Dog) obj;                                 // compare fields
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

    /** @return the dog's info, one field per line */
    @Override
    public String toString() {
        return String.format("Type: Dog\nName: %s\nAge: %d\nSpecies: %s\nColor: %s",
                name, age, species, color);
    }
}
