/*
 * Class: CMSC 203
 * Instructor: Prof. Thai
 * Description: Manages the circus data: lists of animals, persons and buildings.
 *     Can add and display each, sort the animals by age or name with
 *     selection sort, and search for an animal by name.
 * Due: 12/12/2026
 * Platform/Compiler: Eclipse, Java (JDK 25)
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Akene Crosse
 */

import java.util.ArrayList;
import java.util.List;

public class Circus {
    private List<Animal> animals;
    private List<Person> persons;
    private List<Building> buildings;


    public Circus() {
        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();

    }

    // Add building
    /**
     * Adds a building to the circus.
     *
     * @param building the building to add
     */
    public void addBuilding(Building building) {
        buildings.add(building);
    }

    /** @return the list of buildings */
    public List<Building> getBuildings() {
        return buildings;
    }

    // Display building
    /** Prints every building using its toString(). */
    public void displayAllBuildings() {
        if (buildings.isEmpty()) {
            System.out.println("No buildings in the circus yet.");
            return;
        }
        for (Building b : buildings) {
            System.out.println(b);
            System.out.println();
        }
    }

    // Add person
    /**
     * Adds a person (clerk or acrobat) to the circus.
     *
     * @param person the person to add
     */
    public void addPerson(Person person) {
        persons.add(person);
    }

    /** @return the list of persons */
    public List<Person> getPersons() {
        return persons;
    }

    // Display person
    /** Prints every person using their toString(). */
    public void displayAllPersons() {
        if (persons.isEmpty()) {
            System.out.println("No persons in the circus yet.");
            return;
        }
        for (Person p : persons) {
            System.out.println(p);
            System.out.println();
        }
    }

    // Add animal
    /**
     * Adds an animal to the circus.
     *
     * @param animal the animal to add
     */
    public void addAnimal(Animal animal) {
        animals.add(animal);
    }

    /** @return the list of animals */
    public List<Animal> getAnimals() {
        return animals;
    }

    // Display animal using toString() method
    /** Prints every animal using its toString(). */
    public void displayAllAnimals() {
        if (animals.isEmpty()) {
            System.out.println("No animals in the circus yet.");
            return;
        }
        for (Animal a : animals) {
            System.out.println(a);
            System.out.println();
        }
    }

    // Selection sort to sort animals by age
    /** Sorts the animals from youngest to oldest using selection sort. */
    public void sortAnimalsByAge() {
        for (int i = 0; i < animals.size() - 1; i++) {
            int minIndex = i;
            // find the youngest animal in the rest of the list
            for (int j = i + 1; j < animals.size(); j++) {
                if (animals.get(j).getAge() < animals.get(minIndex).getAge()) {
                    minIndex = j;
                }
            }
            swap(i, minIndex);
        }
    }

    // Selection sort to sort animals by name
    /** Sorts the animals A to Z by name (ignoring case) using selection sort. */
    public void sortAnimalsByName() {
        for (int i = 0; i < animals.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < animals.size(); j++) {
                if (animals.get(j).getName().compareToIgnoreCase(animals.get(minIndex).getName()) < 0) {
                    minIndex = j;
                }
            }
            swap(i, minIndex);
        }
    }

    // swaps two animals in the list (used by both sorts)
    private void swap(int i, int j) {
        if (i != j) {
            Animal temp = animals.get(i);
            animals.set(i, animals.get(j));
            animals.set(j, temp);
        }
    }

    // Search for an animal by name
    /**
     * Sequential search for an animal by name (ignoring case).
     * Prints the animal if it's found, or a message if it isn't.
     *
     * @param name the name to look for
     * @return the first animal with that name, or null if there isn't one
     */
    public Animal searchAnimalByName(String name) {
        for (Animal a : animals) {
            if (a.getName().equalsIgnoreCase(name.trim())) {
                System.out.println("Animal found:");
                System.out.println(a);
                return a;
            }
        }
        System.out.println("No animal named \"" + name + "\" was found.");
        return null;
    }

}
