import java.util.Scanner;

public class revString {

	public void rev(String r) 
	{
	
		StringBuilder sb = new StringBuilder(r);
		String reverse = sb.reverse().toString();
		System.out.println("Reverse of String: "+reverse);
	}
	
	public void palindrome(String word)
	{
		//String p = word;
		char ch;
		String s ="";
		for(int i=0;i<word.length();i++)
		{
			ch = word.charAt(i);
			s= ch+s;
		}
		System.out.println("Reversed : "+s);
		if(word.equals(s))
		{
			System.out.println("It's Palindrome");
		}
		else
		{
			System.out.println("Not a palindrome");
		}
	}
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the text:");
		String r = scan.nextLine();
		revString rs = new revString();
		rs.rev(r);
		rs.palindrome(r);
		
	}

}
