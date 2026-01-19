//To finder Odd or Even Number

import java.util.Scanner;

public class oddEven {
	
	public void oddEvenNumber()
	{
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int number = scanner.nextInt();
		
		if(number % 2 == 0)
		{
			System.out.println(number+" is an even number");
		}
		else
		{
			System.out.println(number+ " ia an odd number");
		}
	}

	public static void main(String[] args) {
		
		oddEven oe = new oddEven();
		oe.oddEvenNumber();

	}

}
