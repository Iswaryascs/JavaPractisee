import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the String: ");
		String word = scan.nextLine();
		
		char ch;
		String s ="";
		for(int i =0; i<word.length();i++)
		{
			ch = word.charAt(i);
			s = ch + s;
		}
		System.out.println("Reversed String : "+s);
		
	}

}


