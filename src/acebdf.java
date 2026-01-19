
public class acebdf {

	public static void main(String[] args) {
		
		String a ="aceg";
		String b ="";
		 for(char c : a.toCharArray())
		 {
			 char next = (char) (c+1); // move to next character ASCII Value
			 b += next;
		 }
		 System.out.println(b);
	}

}
