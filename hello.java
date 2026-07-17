import java.util.Scanner;
class hello
{
    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the First number");
        double num1 = scan.nextDouble();
        System.out.println("Enter the Second number");
        double num2 = scan.nextDouble();
        
        System.out.println("Select the operator");
         System.out.println("1. +");
         System.out.println("2. -");
         System.out.println("3. *");
          System.out.println("4. /");
          double  operator = scan.nextDouble();
          if(operator==1)
          {
            System.out.println("The Added number is " + (num1+num2));
          }
          else if(operator==2)
          {
            System.out.println("The Subractor number is "+(num1-num2));
          }
          else if(operator==3)
          {
            System.out.println("The Multiplied number is "+(num1*num2));
          }
          else if(operator==4)
          {
            if(num2!=0)
            {
                System.out.println("The divided number is "+(num1/num2));
            }
            else
            {
                System.out.println("It is Undefined!");
            }
          }


    }
}
