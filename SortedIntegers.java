import java.util.Collections;
import java.util.LinkedList;
import java.util.Scanner;

/**
 * SortedIntegers reads integers from the user using Scanner.
 * The integers are then sorted in ascending order using 
 * Java Collections Framework, and the resulting sorted linked 
 * list is printed when the user inputs "done".
 */
public class SortedIntegers {
    /**
     * In the main method, the Scanner class is presented. 
     * The Scanner class from the java.util package is used to parse 
     * primitive types from user input. It will turn input into an integer,
     * and ask the user for new input if an integer is not given.
     * The collections framework is also used. After the user is "done", 
     * Collections will sort and print the given set of integers.
     * 
     * Each parsed integer is added to the LinkedList<Integer>, which is a 
     * built in class. The linked list stores elements as nodes that can reference
     * previous and next nodes.
     */
    public static void main(String[] args) {
        LinkedList<Integer> integers = new LinkedList<>();

        try (Scanner in = new Scanner(System.in)) {
            while (true) {
                System.out.print("Enter an integer (or type 'done' to finish): ");
                String line = in.nextLine().trim();
                if (line.equalsIgnoreCase("done")) break;

                try {
                    integers.add(Integer.parseInt(line));
                } catch (NumberFormatException e) {
                    System.out.println("Not an integer. Try again.");
                }
            }
        }

        Collections.sort(integers); // reuse framework sort
        System.out.println("\nSorted numbers:");
        for (int v : integers) {
            System.out.println(v);
        }
    }
}
