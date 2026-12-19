import java.util.*;
public class Calculatortester {
    public float add(float a, float b) {
        return a + b;
    }
    public float subtract(float a, float b) {
        return a - b;
    }
    public float multiply(float a, float b) {
        return a * b;
    }
    public float divide(float a, float b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }
    public float power(float a, float b) {
        return (float) Math.pow(a, b);
    }
    public float squareRoot(float a) {
        if (a < 0) {
            throw new IllegalArgumentException("Cannot take square root of negative number");
        }
        return (float) Math.sqrt(a);
    }
    public float percentage(float a, float b) {
        return (a / b) * 100;
    }
    public static void main(String[] args) {
        try {
            
       
       Calculatortester calculator = new Calculatortester();

       Scanner sc = new Scanner(System.in);
       System.out.println("Enter first number: ");
       float input1 = sc.nextFloat();
       System.out.println("Enter second number: ");
       float input2 = sc.nextFloat();

       System.out.println("Choose operation: ");
       Integer choice = sc.nextInt();

       switch(choice)
       {
           case 1:
               System.out.println("Addition: " + calculator.add(input1, input2));
               break;
           case 2:
               System.out.println("Subtraction: " + calculator.subtract(input1, input2));
               break;
           case 3:
               System.out.println("Multiplication: " + calculator.multiply(input1, input2));
               break;
           case 4:
               System.out.println("Division: " + calculator.divide(input1, input2));
               break;
           case 5:
               System.out.println("Power: " + calculator.power(input1, input2));
               break;
           case 6:
               System.out.println("Square Root of first number: " + calculator.squareRoot(input1));
               System.out.println("Square Root of second number: " + calculator.squareRoot(input2));
               break;
           case 7:
               System.out.println("Percentage: " + calculator.percentage(input1, input2) + "%");
               break;
           default:
               System.out.println("Invalid choice");
       }
       sc.close();
    }
    catch (InputMismatchException e) {
        System.out.println("Invalid input. Please enter a valid number.");
    } catch (IllegalArgumentException e) {
        System.out.println(e.getMessage());
    } catch (Exception e) {
        System.out.println("An error occurred: " + e.getMessage());
    }


    }
    
}