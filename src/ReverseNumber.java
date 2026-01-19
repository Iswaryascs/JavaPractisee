import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int number = scanner.nextInt();
		
		int reversed =0;
		
		 // Loop until the number becomes 0
		while(number!= 0)
		{
			int digit = number % 10; //we will get exact last digit 1234 = 4
			reversed = reversed *10 + digit; //add it to reversed 4
			number =	number/10;	// remove last digit 123
		}
		System.out.println("Reserved Integer = "+reversed);
		
	}
}
