// 1)java code for hello world
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
//2)taking input from user
import java.util.Scanner;

public class SimpleInput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Type something: ");
        String text = scanner.nextLine(); 

        System.out.println("You typed: " + text);
        
        scanner.close();
    }
}
//3)code for if else
public class DecisionMaking {
    public static void main(String[] args) {
        int age = 20;

        // Check if the age is 18 or older
        if (age >= 18) {
            System.out.println("You are eligible to vote.");
        } else {
            System.out.println("You are not eligible to vote.");
        }
    }
}
//3b)code for loop
public class Main {
    public static void main(String[] args) {
        // A simple loop that runs 5 times
        for (int i = 1; i <= 5; i++) {
            System.out.println("Number: " + i);
        }
    }
}
//3c)code for while loop
public class Main {
    public static void main(String[] args) {
        // 1. Create a variable and set it to 1
        int count = 1;

        // 2. Loop runs as long as count is less than or equal to 5
        while (count <= 5) {
            System.out.println(count);

            // 3. Add 1 to count so the loop doesn't run forever
            count++; 
        }
    }
}
// 3d) code for do while loop
public class DoWhileExample {
    public static void main(String[] args) {
        int count = 1; // 1. Initialize the starting number

        do {
            System.out.println("Count is: " + count); // 2. Run this code first
            count++; // 3. Increase the count by 1
        } while (count <= 5); // 4. Check condition at the end (Don't forget the semicolon!)
    }
}
//3e)code for switch case
public class Main {
    public static void main(String[] args) {
        int dayNumber = 3;

        // The switch statement evaluates the dayNumber variable
        switch (dayNumber) {
            case 1:
                System.out.println("Monday");
                break; // Exits the switch block
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday"); // This will run
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid day number"); // Runs if no case matches
                break;
        }
    }
}
//4)to check even or odd
import java.util.Scanner;

public class EvenOddCheck {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();
        
        // Check if the number is divisible by 2
        if (number % 2 == 0) {
            System.out.println(number + " is an even number.");
        } else {
            System.out.println(number + " is an odd number.");
        }
        
        // Close the scanner resource
        scanner.close();
    }
}
//5) code for checking the largest number in the 3 inputs
import java.util.Scanner;

public class LargestNumber {
    public static void main(String[] args) {
        // Create scanner object to read user input
        Scanner scanner = new Scanner(System.String.in);
        
        System.out.println("Enter three numbers: ");
        double num1 = scanner.nextDouble();
        double num2 = scanner.nextDouble();
        double num3 = scanner.nextDouble();
        
        // Logic to determine the largest number
        if (num1 >= num2 && num1 >= num3) {
            System.out.println("The largest number is: " + num1);
        } else if (num2 >= num1 && num2 >= num3) {
            System.out.println("The largest number is: " + num2);
        } else {
            System.out.println("The largest number is: " + num3);
        }
        
        // Close the scanner to release resources
        scanner.close();
    }
}
//6)program to print multlipication table
import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a number to print its multiplication table: ");
        int number = scanner.nextInt();
        
        System.out.println("\nMultiplication Table for " + number + ":");
        System.out.println("---------------------------------");
        
        // Loop 10 times to generate and print the table lines
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
        
        // Close the scanner to avoid resource leaks
        scanner.close();
    }
}
//7)reversing a number
import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter an integer to reverse: ");
        int num = scanner.nextInt();
        
        int originalNum = num; // Store original number for final print
        int reversed = 0;
        
        // Loop runs until the number becomes 0
        while (num != 0) {
            int digit = num % 10;          // Extract the last digit
            reversed = reversed * 10 + digit; // Append digit to reversed number
            num /= 10;                     // Remove the last digit
        }
        
        System.out.println("Original Number: " + originalNum);
        System.out.println("Reversed Number: " + reversed);
        
        scanner.close();
    }
}
//8)to find factorial of a number
import java.util.Scanner;

public class FactorialIterative {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a non-negative integer: ");
        int num = scanner.nextInt();
        
        // Validation: Factorials are not defined for negative numbers
        if (num < 0) {
            System.out.println("Error: Factorial is not defined for negative numbers.");
        } else {
            long factorial = 1; // Used long to handle larger result values
            
            for (int i = 1; i <= num; i++) {
                factorial *= i; // Multiplies factorial by the current loop counter
            }
            
            System.out.println("Factorial of " + num + " is: " + factorial);
        }
        
        scanner.close();
    }
}
//9) to read and print a string
import java.util.Scanner;

public class ReadAndPrintString {
    public static void main(String[] args) {
        // Create a Scanner object to read execution input from the keyboard
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for input
        System.out.print("Enter a string: ");

        // Read the entire line of text entered by the user
        String userInput = scanner.nextLine();

        // Print the string back to the console
        System.out.println("You entered: " + userInput);

        // Close the scanner resource
        scanner.close();
    }
}
//10) to reverse a string
public class ReverseStringStringBuilder {
    public static void main(String[] args) {
        String original = "Hello World";
        
        // Pass the string to StringBuilder and call reverse()
        String reversed = new StringBuilder(original).reverse().toString();
        
        System.out.println("Original: " + original);
        System.out.println("Reversed: " + reversed);
    }
}
//11)to count vowels in a string
import java.util.Scanner;

public class VowelCounter {
    public static void main(String[] args) {
        // Create a Scanner object to get user input
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        
        // Count the vowels
        int vowelCount = countVowels(input);
        
        // Display the result
        System.out.println("Total number of vowels: " + vowelCount);
        
        scanner.close();
    }

    /**
     * Helper method to count vowels in a given string.
     */
    public static int countVowels(String str) {
        int count = 0;
        
        // Convert the string to lowercase to minimize comparison checks
        String lowerStr = str.toLowerCase();
        
        // Loop through each character of the string
        for (int i = 0; i < lowerStr.length(); i++) {
            char ch = lowerStr.charAt(i);
            
            // Check if the character matches any vowel
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }
        
        return count;
    }
}
//12)to check if a string is palindrome or not
import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = scanner.next();

        // Reverse the text using StringBuilder
        String reversed = new StringBuilder(text).reverse().toString();

        // Check if the original text matches the reversed text
        if (text.equalsIgnoreCase(reversed)) {
            System.out.println("It is a palindrome.");
        } else {
            System.out.println("It is not a palindrome.");
        }
        scanner.close();
    }
}
//13)to swap 2 numbers
public class SwapWithTemp {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        System.out.println("Before Swap: a = " + a + ", b = " + b);

        // Swapping logic
        int temp = a; // temp holds 10
        a = b;        // a becomes 20
        b = temp;     // b becomes 10

        System.out.println("After Swap: a = " + a + ", b = " + b);
    }
}
//14)for matrix addition and matrix multliplication
public class ShortMatrix {
    public static void main(String[] args) {
        int[][] A = {{1, 2}, {3, 4}};
        int[][] B = {{5, 6}, {7, 8}};
        int r = A.length, c = A[0].length, cb = B[0].length;

        // Addition
        System.out.println("Addition:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) System.out.print((A[i][j] + B[i][j]) + " ");
            System.out.println();
        }

        // Multiplication
        System.out.println("\nMultiplication:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < cb; j++) {
                int sum = 0;
                for (int k = 0; k < c; k++) sum += A[i][k] * B[k][j];
                System.out.print(sum + " ");
            }
            System.out.println();
        }
    }
}


