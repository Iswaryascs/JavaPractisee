//Fibonacci Series

import java.util.Scanner;

public class FibonacciSeries {
	
	//Using Recursion
	public static int fib(int n)
	{
		if(n <=1)
		{
			return n;
		}
		// Recursive case: F(n) = F(n-1) + F(n-2) recursively calls itself twice
		return fib(n-1) + fib(n-2); 
	}

	public static void main(String[] args) {
	
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int number = scanner.nextInt();
		
		int first =0;
		int second =1;
		int next = 0;
		System.out.print(first+" , "+second);
		for(int i=2;i<number;i++)
		{
			next =first+second;
			System.out.print(", "+next);
			first=second;
			second =next; 
			
		}
		//Recursion
		int n =10;
		
		System.out.println(); 
		System.out.println("Fibonacci series up to " + n + " terms:");
		for(int j=0;j<n;j++)
		{
		 System.out.print(fib(j) + " , ");	
		}
		
		System.out.println();
		
		
	}
	

}
