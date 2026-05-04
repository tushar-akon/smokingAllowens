import java.util.*;


public class Main {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Your Age = ");
        int age = input.nextInt();
        int check = 20;
        int over =60;
        if (age>over){
            System.out.println("You are too old to die");
        } else if (age>check) {
            System.out.println("you are an adult to smoke and die");

        } else {
            System.out.println("Grab your Drink kid");
        }


    }
}
