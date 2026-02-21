import java.util.Scanner;

public class Operators {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first number:");
        int a = sc.nextInt();

        System.out.println("Enter the second number:");
        int b = sc.nextInt();

        System.out.println("Add of two nums: " + (a + b));
        System.out.println("Sub of two nums: " + (a - b));
        System.out.println("Mul of two nums: " + (a * b));
        System.out.println("Div of two nums: " + (a / b));
        System.out.println("Mod of two nums: " + (a % b));

        //leap year program
        System.out.println("Enter a year:");
        int year = sc.nextInt();

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println("It is a Leap Year");
        } else {
            System.out.println("It is not a Leap Year");
        }

        //swap using with variable
        System.out.println("Swap Using Third Variable:");
        int x = a;
        int y = b;
        int temp;

        temp = x;
        x = y;
        y = temp;

        System.out.println("After Swapping:");
        System.out.println("x = " + x);
        System.out.println("y = " + y);

        //swap using without 3rd variable
        System.out.println("Swap Without Third Variable:");

        x = a;
        y = b;

        x = x + y;
        y = x - y;
        x = x - y;

        System.out.println("After Swapping:");
        System.out.println("x = " + x);
        System.out.println("y = " + y);

      } 
    }
  
}
