import java.util.Scanner;

public class MortgageCalculator {
    public static void main(String[] args)
    {
        System.out.print("Welcome to Mortgage calculator!!!!");
        Scanner scan = new Scanner(System.in);
        int credit = 0;
        double salary = 0;
        double loan=0;
        double monthly=0;
        double r =0;
        int n=0;
        double Mortgage=0;
        boolean criminal_record = false;
        
        while(true)
        {
            System.out.println("Enter your credit score (0-500): ");
            while (!scan.hasNextInt()) {
                System.out.println("Invalid intezer inout again");
                scan.next();
                
            }
            credit = scan.nextInt();
            if(credit<300 || credit>500)
            {
                System.out.println("Invalid credit!!");
                break;
            }
            else{
                System.out.println("Enter your salary: ");
            salary = scan.nextDouble();
            System.out.println("Did you have any criminal record? (YES/NO): ");
            String answer = scan.next().toLowerCase();
            if (answer.equals("yes"))
            {
                criminal_record = true;
            }
            else if (answer.equals("no")) {
                criminal_record = false;
            }
            else {
                System.out.println("Invalid input! Please enter yes or no.");
                
            }

               
            if (credit>=300 && !criminal_record){
                System.out.println("you are eligable for the loan!");
                System.out.print("How much loan do you want? :");
            loan = scan.nextDouble();
            if (loan >= (2*salary)) {
                System.out.println("You are not eligible for loan!!");
            }
            else {
                System.out.print("What will be the tenure: ");
                n = scan.nextInt();
                System.out.print("how much interest rate: ");
                monthly = scan.nextDouble();
                r = monthly/(100*12);
              Mortgage=(loan*r*Math.pow((1+r),n))/((Math.pow((1+r),n))-1);
              System.out.println("Your monthly EMI is: "+Mortgage);
              break;
            }

            }
            else{
                System.out.println("You are not eligable for the loan!!");
                break;
            }
                }            
    
            }

        }


        }
        
        
    

