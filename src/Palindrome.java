import java.util.HashSet;
import java.util.Scanner;

public class Palindrome {
	
	public void palin(int numb)
	{
		int res = numb;
		int reverse =0;
		while(numb>0)
		{
			int a = numb%10;//get the last digit
		    reverse = reverse * 10 +a;
			numb = numb/10; //remove the last digit
		}
		if(reverse ==res)
		{
			System.out.println("It's a palindrome");
		}
		else
		{
			System.out.println("Not a palindrome");
		}
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int numb = scanner.nextInt();	
		Palindrome p = new Palindrome();
		p.palin(numb);
		

	}

}
