import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LC_SortVowels {
	
	public String sortVowels(String s)
	{
		String vowels ="aeiouAEIOU";
		List<Character> vowelList = new ArrayList<Character>();
		
		for(char c : s.toCharArray())
		{
			if(vowels.indexOf(c) != -1) //firt index(I) = 8 , 8 != -1, condition pass
			{
				vowelList.add(c);
			}
		}
		Collections.sort(vowelList);
		
		StringBuilder sb = new StringBuilder();
		int vowelIndex = 0;
		
		for(char c : s.toCharArray())
		{
			if(vowels.indexOf(c) != -1)
			{
				sb.append(vowelList.get(vowelIndex++));
			}
			else
			{
				sb.append(c);
			}
		}
		
		return sb.toString();
		
	}

	public static void main(String[] args) {
		
		LC_SortVowels sv = new LC_SortVowels();
		System.out.println(sv.sortVowels("IcecrEam"));
	}

}
