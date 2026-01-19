import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
	
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int numb = scanner.nextInt();
		
		int factorial =1;
		for(int i = 1;i<=numb;i++)
		{
			factorial = factorial *i;
		}
		System.out.println("Factorial = "+factorial);
	}

}
