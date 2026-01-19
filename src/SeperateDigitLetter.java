import java.util.Scanner;
public class SeperateDigitLetter {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the input:");
		String s =scan.nextLine();
		
		String letter="";
	    String dig ="";
	    
		for(char c : s.toCharArray())
		{
			if(Character.isLetter(c)) letter += c;
			
			if(Character.isDigit(c)) dig +=c;
		}
		
		System.out.println("Letter: "+letter);
		System.out.println("Digit: "+dig);

	}

}
