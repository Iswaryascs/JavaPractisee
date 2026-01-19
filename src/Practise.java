import java.util.Scanner;

public class Practise
{
	public int rev(int d)
	{
		int number =0;
		int digit= 0;
		//int b;
		
		while(d!=0)
		{
			number = d%10; // get the last digit 1234 -> 4
			digit = digit*10 + number;  //0*10 -> 0+4 =4
			d = d/10; // remove the last digit 1234-> 123
		}
		return digit;
	}
	
	public void sum(int num)
	{
		int add=0;
		while(num>0)
		{
			int n = num%10;
			add = add+n;
			num = num/10;
		}
		System.out.println("Sum of digits: " +add);
	}
	
	public static void main(String arg[])
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int d =scan.nextInt();
		Practise p = new Practise();
		System.out.println(p.rev(d));
		
		p.sum(d);
		
	}
}