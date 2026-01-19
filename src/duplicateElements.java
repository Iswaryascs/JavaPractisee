import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class duplicateElements {
	public void dupNumb() {
		
		Integer[] arr = new Integer[] {1,2,3,4,5};
		List<Integer> num = Arrays.asList(arr);
		
		Set<Integer> set = new HashSet<Integer>();
		
		num.stream().filter(a -> !set.add(a)).forEach(System.out::println);
		
	}

	public void dupString(String val)
	{
		List<Character> letter = new ArrayList<Character>(); 
		
		for(char c : val.toCharArray())
		{
			letter.add(c);
		}
		Set<Character> set = new HashSet<Character>();
		
		letter.stream().filter(ch -> !set.add(ch))
		.forEach(System.out::println);
	}
	public static void main(String[] args) {
		duplicateElements d = new duplicateElements();
		d.dupNumb();
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the String:");
		String val = scan.nextLine();
		d.dupString(val);
	}

}
