import java.util.Collections;
import java.util.Scanner;
import java.util.Stack;

/**
 * @author Dora Munter
 * @version 2.0 - Stack
 * 
 * SortedIntegers reads integers from the user using Scanner.
 * The integers are then sorted in ascending order using 
 * Java Collections Framework, and the resulting sorted Stack
 * is printed when the user inputs "done".
 *
 * Collections, Scanner, and Stack are standard Java library classes I’m reusing.
 * Scanner gathers user input and parses integers, so I don’t need to write a 
 * custom input loop. I use Collections (specifically Collections.sort) to sort 
 * the numbers instead of writing my own sort. Stack stores the values; 
 * it’s a LIFO structure, though here I’m just using it as a List implementation 
 * for sorting, so I didn’t need to implement a stack by hand.
 * 
 * I copied the input loop from Project 4, and only changed the 
 * container from a LinkedList to a Stack.
 * 
 * Data Flow in Stack Program:
 * User Input --> Scanner --> List/Stack --> Sort --> Print
*/

public class SortedIntegers2 {
    /**
     * In the main method, the Scanner class is presented. 
     * The Scanner class from the java.util package is used to parse 
     * primitive types from user input. It will turn input into an integer,
     * and ask the user for new input if an integer is not given.
     * The collections framework is also used. After the user is "done", 
     * Collections will sort and print the given set of integers.
     * 
     * Each parsed integer is added to the Stack<Integer>, which is a 
     * built in class. 
    */

    public static void main(String[] args) {
        Stack<Integer> integers = new Stack<>();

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

        Collections.sort(integers); 
        System.out.println("\nSorted numbers:");
        for (int v : integers) {
            System.out.println(v);
        }
    }
}
