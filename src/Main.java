import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        double f = 0;
        while (f >=-460) {
            f = fahr();
        double c = cel(f);
        output(c);
        }
    }

// Separate the code that collects user input, the code that converts temperatures,
// and the code that displays the output into different methods.
// The program should repeat until the user enters a value less than -460
    static double fahr(){
        System.out.println("What is the temperature in Fahrenheit?");
        double far = input.nextDouble();
        return far;
    }
    static double cel(double abc){
        double c = (abc-32)*5/9;
        return c;

    }

    static void output(double bob) {
        System.out.println("the temperature is ");
        System.out.printf("%.2f", bob);
        System.out.println(" Celcius");

    }

}