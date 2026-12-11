/*
   Write a Java program to read two numbers and display “First number is greater” if the first number is greater than the second number.   
*/
//Import statement
import java.util.Scanner;
class Display
{
   public static void main(String[]args)
    {
      Scanner ww = new Scanner(System.in);
      
      //Input
      System.out.print("Enter the first number: ");
      int number1 = ww.nextInt();

      System.out.print("Enter the second number: ");
      int number2 = ww.nextInt();

      if (number1 > number2)
    {  
      //Display
      System.out.println("the first number is greater ");
    } 
  
      ww.close();

   }
}