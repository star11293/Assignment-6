/*
 * Class: CMSC 203
 * Instructor: Prof. Thai
 * Description: Menu-driven driver for Bob's Circus Management System. Lets the
 *     user add animals, persons and buildings, generate tickets, display,
 *     sort and search. Bad number input is handled with
 *     CustomInputMismatchException so the program doesn't crash.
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
import java.util.NoSuchElementException;
import java.util.Scanner;

public class CircusDriverApp {
    public static void main(String[] args) {
        Circus circus = new Circus();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        System.out.println("Welcome to Bob's Circus Management System!");

        while (!exit) {
            try {
                // Display menu
                System.out.println("\nMenu:");
                System.out.println("1. Add Animal");
                System.out.println("2. Add Person");
                System.out.println("3. Add Building");
                System.out.println("4. Generate Ticket");
                System.out.println("5. Display All Animals");
                System.out.println("6. Display All Persons");
                System.out.println("7. Display All Buildings");
                System.out.println("8. Sort Animals by Age");
                System.out.println("9. Sort Animals by Name");
                System.out.println("10. Search Animal by Name");
                System.out.println("11. Exit\n");

                System.out.print("Choose an option: ");

                // Use validateInput method
                int choice = 0;
                boolean validInput = false;

                // Retry until valid input is received
                while (!validInput) {
                    try {
                        choice = validateInput(scanner);
                        validInput = true;
                    } catch (CustomInputMismatchException e) {
                        System.out.println(e.getMessage());
                        System.out.print("Choose an option: ");
                    }
                }


                switch (choice) {
                    case 1:
                        handleAddAnimal(circus, scanner);
                        break;
                    case 2:
                        handleAddPerson(circus, scanner);
                        break;
                    case 3:
                        handleAddBuilding(circus, scanner);
                        break;
                    case 4:
                        handleGenerateTicket(scanner);
                        break;
                    case 5:
                        System.out.println("Displaying all animals:");
                        System.out.println("---------------------------");
                        circus.displayAllAnimals();
                        break;
                    case 6:
                        System.out.println("Displaying all persons:");
                        System.out.println("---------------------------");
                        circus.displayAllPersons();
                        break;
                    case 7:
                        System.out.println("Displaying all buildings:");
                        System.out.println("---------------------------");
                        circus.displayAllBuildings();
                        break;
                    case 8:
                        System.out.println("Sorting animals by age...");
                        circus.sortAnimalsByAge();
                        System.out.println("Animals sorted by age.");
                        break;
                    case 9:
                        System.out.println("Sorting animals by name...");
                        circus.sortAnimalsByName();
                        System.out.println("Animals sorted by name.");
                        break;
                    case 10:
                        System.out.print("Enter the name of the animal to search: ");
                        scanner.nextLine(); // Consume the leftover newline
                        String searchName = scanner.nextLine();
                        circus.searchAnimalByName(searchName);
                        break;
                    case 11:
                        exit = true;
                        System.out.println("Exiting Bob's Circus Management System. Goodbye!\n");
                        System.out.println("Programmer: Akene Crosse");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose again.");
                }

                } catch (NoSuchElementException e) {
                    // no more input at all (input stream closed), so just stop
                    System.out.println("\nNo more input. Exiting.");
                    exit = true;
                } catch (Exception e) {
                    System.out.println("An unexpected error occurred: " + e.getMessage());
                    e.printStackTrace();
                }

        }

        scanner.close();
    }


    private static int validateInput(Scanner scanner) throws CustomInputMismatchException {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine(); // throw away the bad input so it doesn't loop forever
            throw new CustomInputMismatchException("Invalid input. Please enter a whole number.");
        }
    }

    // keeps asking until the user types a whole number in the range
    private static int readInt(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = validateInput(scanner);
                scanner.nextLine(); // eat the rest of the line
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a number from " + min + " to " + max + ".");
            } catch (CustomInputMismatchException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // keeps asking until the user types a number that's at least min
    private static double readDouble(Scanner scanner, String prompt, double min) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = scanner.nextDouble();
                scanner.nextLine();
                if (value >= min) {
                    return value;
                }
                System.out.println("Please enter a number that is at least " + min + ".");
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // handleAddAnimal()
    private static void handleAddAnimal(Circus circus, Scanner scanner) {
        scanner.nextLine(); // leftover newline from the menu choice
        System.out.println("\nAnimal type:");
        System.out.println("1. Dog");
        System.out.println("2. Horse");
        System.out.println("3. Bird");
        System.out.println("4. Lion");
        int type = readInt(scanner, "Enter your choice: ", 1, 4);

        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();
        int age = readInt(scanner, "Enter age: ", 0, 100);
        System.out.print("Enter species/breed: ");
        String species = scanner.nextLine().trim();
        System.out.print("Enter color: ");
        String color = scanner.nextLine().trim();

        Animal animal;
        switch (type) {
            case 1:
                animal = new Dog(name, age, species, color);
                break;
            case 2:
                animal = new Horse(name, age, species, color);
                break;
            case 3:
                animal = new Bird(name, age, species, color);
                break;
            default:
                animal = new Lion(name, age, species, color);
        }
        circus.addAnimal(animal);
        System.out.println("Animal added:");
        animal.makeSound();   // polymorphism - each animal does its own thing
        animal.move();
    }

    // handleAddPerson()
    private static void handleAddPerson(Circus circus, Scanner scanner) {
        scanner.nextLine();
        System.out.println("\nPerson type:");
        System.out.println("1. Clerk");
        System.out.println("2. Acrobatic");
        int type = readInt(scanner, "Enter your choice: ", 1, 2);

        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();
        int age = readInt(scanner, "Enter age: ", 0, 120);
        int years = readInt(scanner, "Enter years worked: ", 0, 100);
        System.out.print("Enter job: ");
        String job = scanner.nextLine().trim();

        Person person = (type == 1) ? new Clerk(name, age, years, job)
                                    : new Acrobatic(name, age, years, job);
        circus.addPerson(person);
        System.out.println("Person added:\n" + person);
    }

    // handleAddBuilding()
    private static void handleAddBuilding(Circus circus, Scanner scanner) {
        scanner.nextLine();
        System.out.println("\nBuilding type:");
        System.out.println("1. Arena");
        System.out.println("2. Ticketing Office");
        int type = readInt(scanner, "Enter your choice: ", 1, 2);

        System.out.print("Enter color: ");
        String color = scanner.nextLine().trim();
        double length = readDouble(scanner, "Enter length: ", 0);
        double width = readDouble(scanner, "Enter width: ", 0);

        Building building = (type == 1) ? new Arena(color, length, width)
                                        : new TicketingOffice(color, length, width);
        circus.addBuilding(building);
        System.out.println("Building added:\n" + building);
    }

    /**
     * Works out the cost of one group of tickets. The day, customer and seat
     * discounts are added together and taken off the price, and T-level seats
     * double the price first.
     *
     * @param basePrice        regular price of one ticket
     * @param dayDiscount      discount for the day (0.10 = 10%)
     * @param customerDiscount discount for the customer type
     * @param seatMultiplier   2.0 for T-level, 1.0 otherwise
     * @param seatDiscount     0.05 for upper level, 0.0 otherwise
     * @param numberOfTickets  how many tickets
     * @return the total cost of the group
     */
    public static double calculateTicketPrice(double basePrice, double dayDiscount,
            double customerDiscount, double seatMultiplier, double seatDiscount,
            int numberOfTickets) {
        double totalDiscount = dayDiscount + customerDiscount + seatDiscount;
        double pricePerTicket = basePrice * seatMultiplier * (1 - totalDiscount);
        return pricePerTicket * numberOfTickets;
    }

    private static void handleGenerateTicket(Scanner scanner) {
        double totalAmount = 0;
        double basePrice;
        StringBuilder ticketDetails = new StringBuilder();
        boolean addMoreTickets = true;

        scanner.nextLine(); // leftover newline from the menu choice
        basePrice = readDouble(scanner, "\nEnter ticket base price: ", 0);

        ticketDetails.append(String.format("Regular ticket price: $%.2f%n%n", basePrice));

        while (addMoreTickets) {
            // Select day of the week
            System.out.println("\nSelect day of the week:");
            for (int i = 0; i < DayOfWeek.values().length; i++) {
                DayOfWeek day = DayOfWeek.values()[i];
                if (day.getDiscount() > 0) {
                    System.out.printf("%d. %s (%.0f%% discount)%n", i + 1, day, day.getDiscount() * 100);
                } else {
                    System.out.printf("%d. %s%n", i + 1, day);
                }
            }
            int dayChoice = readInt(scanner, "\nEnter your choice: ", Integer.MIN_VALUE, Integer.MAX_VALUE);

            if (dayChoice < 1 || dayChoice > DayOfWeek.values().length) {
                System.out.println("Invalid choice. Please select a valid day.");
                continue;
            }

            DayOfWeek selectedDay = DayOfWeek.values()[dayChoice - 1];
            double dayDiscount = selectedDay.getDiscount();

            // Select customer type
            System.out.println("\nEnter customer type:");
            System.out.println("1. Child (10% discount)");
            System.out.println("2. Student (10% discount)");
            System.out.println("3. Adult");
            System.out.println("4. Senior (5% discount)");
            int customerType = readInt(scanner, "\nEnter your choice: ", Integer.MIN_VALUE, Integer.MAX_VALUE);

            double customerDiscount = 0.0;
            String customerTypeName = "";
            switch (customerType) {
                case 1:
                    customerDiscount = 0.10;
                    customerTypeName = "child";
                    break;
                case 2:
                    customerDiscount = 0.10;
                    customerTypeName = "student";
                    break;
                case 3:
                    customerTypeName = "adult";
                    break;
                case 4:
                    customerDiscount = 0.05;
                    customerTypeName = "senior";
                    break;
                default:
                    System.out.println("Invalid customer type. Please try again.");
                    continue;
            }

            // Select seat location
            System.out.println("\nSeat Location in the Arena:");
            System.out.println("1. Lower level");
            System.out.println("2. T-level (double ticket price)");
            System.out.println("3. Upper level (5% discount)");
            int seatLocation = readInt(scanner, "\nEnter your choice: ", Integer.MIN_VALUE, Integer.MAX_VALUE);

            if (seatLocation < 1 || seatLocation > 3) {
                System.out.println("Invalid seat location. Please try again.");
                continue;
            }

            double seatMultiplier = (seatLocation == 2) ? 2.0 : 1.0;
            double seatDiscount = (seatLocation == 3) ? 0.05 : 0.0;
            String seatName = (seatLocation == 1) ? "lower level"
                            : (seatLocation == 2) ? "T-level" : "upper level";

            int numberOfTickets = readInt(scanner, "Enter number of tickets: ", 1, 1000);

            // Calculate discounts and total price for this batch of tickets
            double batchTotal = calculateTicketPrice(basePrice, dayDiscount, customerDiscount,
                    seatMultiplier, seatDiscount, numberOfTickets);

            // Add to total amount
            totalAmount += batchTotal;

            // Append details of this batch to the ticket details
            ticketDetails.append(String.format("%d %s ticket(s), %s seat, on %s: $%.2f%n",
                    numberOfTickets, customerTypeName, seatName, selectedDay, batchTotal));

            // Append the discounts that were applied
            ticketDetails.append(String.format("   Day discount: %.0f%%, Customer discount: %.0f%%, "
                    + "Seat discount: %.0f%%%s%n%n",
                    dayDiscount * 100, customerDiscount * 100, seatDiscount * 100,
                    (seatMultiplier > 1) ? ", T-level price doubled" : ""));

            // Ask user to add more tickets
            System.out.print("\nDo you want to add more tickets? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();
            addMoreTickets = response.equals("y");
        }

        // Display ticket calculation details
        System.out.println("\nTicket Calculation Details:");
        System.out.println("---------------------------");
        System.out.println(ticketDetails);

        // Display final total amount
        System.out.printf("Final Total Amount: $%.2f%n", totalAmount);
        System.out.println("Enjoy the show!");
    }



}
