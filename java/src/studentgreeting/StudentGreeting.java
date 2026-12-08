package studentgreeting;
import java.util.Scanner;

public class StudentGreeting {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Student Greeting v1.1.0");
        System.out.print("What is your name? ");

        System.out.print("How old are you? ");
        int age = Integer.parseInt(input.nextLine());
        System.out.println("In 10 years you will be "+ (age+10) + " years old.");
        
        String name = input.nextLine();
        System.out.println("Hello, "+ name + "!");
    }
    
}
