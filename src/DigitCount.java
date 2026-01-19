import java.util.Scanner;

public class DigitCount {
	
	public int DigitC(int digit)
	{
		int a=0;
		if(digit<0)
		{
			digit = digit * -1;
		}
		else if(digit == 0)
		{
			digit =1;
			//System.out.println( "zero = "+String.valueOf(digit).length());
		}
		while(digit>0)
		{
			 digit /= 10;  //removes the last digit
			a++;
		}
		return a;
	
	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int digit =scanner.nextInt();
		DigitCount d = new DigitCount();
		System.out.println("Number of digits in given number = "+d.DigitC(digit));

		
	}

}
