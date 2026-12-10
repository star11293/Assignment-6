/*
 * Class: CMSC 203
 * Instructor: Prof. Thai
 * Description: A clerk who works at the circus (for example, ticket sales or office work).
 *     Extends the abstract Person class.
 * Due: 12/12/2026
 * Platform/Compiler: Eclipse, Java (JDK 25)
 *
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any other source, and I have
 * not given my code to another student.
 *
 * Print your name here: Akene Crosse
 */

public class Clerk extends Person {
    private String job;

    /**
     * Creates a Clerk. Name, age and years worked go to Person.
     *
     * @param name        the person's name
     * @param age         the person's age
     * @param yearsWorked how many years they've worked at the circus
     * @param job         their job title
     */
    public Clerk(String name, int age, int yearsWorked, String job) {
        super(name, age, yearsWorked);
        this.job = job;
    }

    /**
     * @return the job title
     */
    public String getJob() {
        return job;
    }

    /**
     * @return name, age, years worked and job, each on its own line
     */
    @Override
    public String toString() {
        return String.format("Name: %s\nAge: %d\nYears Worked: %d\nJob: %s",
                getName(), getAge(), getYearsWorked(), job);
    }

}
