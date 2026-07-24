package chapter2;

import java.util.Scanner;

public class LoanQualifier {

    static void main(String[] arg){

        //Initialize what we know

        int requiredSalary = 3000;
        int requiredYearsEmployed = 2;

        // Get what we don't
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your salary");
        int salary = scanner.nextInt();

        System.out.println("Enter the number of years with your current job: ");
        int yearsEmployed = scanner.nextInt();

        scanner.close();
        //Make decision

        if(salary >= requiredSalary){
            if(yearsEmployed >= requiredYearsEmployed){
                System.out.println("Congrats! You qualify for the loan");
            }else{
                System.out.println("Sorry, you must have worked at your current job"
                + requiredYearsEmployed + " years.");
            }
        }
        else{
            System.out.println("Sorry, you must earn at least $"
                    + requiredSalary + " to qualify for the loan {test!}");
        }
    }
}
