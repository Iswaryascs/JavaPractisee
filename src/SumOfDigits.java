import java.util.Scanner;

public class SumOfDigits {

	public static int sumDigit(int numb)
	{
		int sum =0;
		while(numb>0)
		{
			int a = numb % 10;//gets the last digit 1234- 4
			sum = a + sum;
			numb = numb /10;//removes the last digit 1234= 123
		}
		return sum;
	}
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int number = scan.nextInt();
		System.out.println(sumDigit(number));
		

	}

}
