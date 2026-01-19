
public class ReverseWords {

	public static void main(String[] args) {
		
		String s = " sky is blue";
		String words[] = s.trim().split("\\s+");
		String str="";
		
		for(int i=0;i<words.length;i++)
		{
			String word = words[i];
			str = word +" " +str +"		";
			// str += words[i] +"";
			
		}
		System.out.println(str);
	}

}
