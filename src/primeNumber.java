//Java program to check if the number is Prime Number

import java.util.Scanner;

public class primeNumber {
	
	public static boolean isPrime(int number) {
		
		if(number <=1)  //  7 <= 1? No → continue.
		{
			return false;
		}
		for(int i=2;i<=number/2;i++) //7; 2<=7/2=3. Loop i = 2 to 7/2 = 3 → i = 2, 3
			/*
			 * 7 % 2 = 1 (not 0)
			 * 
			 * 7 % 3 = 1 (not 0)
			 */             // No divisor found → return true → 7 is prime   
		{
			if(number %i == 0) // 7%2  not 0
			{
				return false;
			}
		}
		return true;
	}

	 
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int number =scanner.nextInt();
		if(isPrime(number))
		{
			System.out.println(number+ " is prime");
		}
		else
		{
			System.out.println(number+ " is not prime");
		}
		

	}

}
