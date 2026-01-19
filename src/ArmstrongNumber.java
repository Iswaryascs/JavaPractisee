//Find the given number is Armstrong Number

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {
		
		Scanner scanner= new Scanner(System.in);
		System.out.println("Enter the number: ");
		int numb = scanner.nextInt();
		
		int d=0;
		int result =0;
		d= numb;
		int digitPower = String.valueOf(numb).length();  // Count number of digits
		while (numb >0)
		{
			int digit = numb% 10; //gets the last digit
			 numb /= 10; 	      //removes the last digit
			 result +=  Math.pow(digit, digitPower); //Raise each digit to the power of number of digits using Math.pow().
                                                     //sum of values
			 
		}
		
		if(result == d)
		{
			System.out.println("Armstrong Number");
		}
		else
		{
			System.out.println("Not an Armstrong Number");
		}
		
		

	}

}
