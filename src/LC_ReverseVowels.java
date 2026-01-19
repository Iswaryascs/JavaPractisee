
public class LC_ReverseVowels {

	public String reverseVowels(String s)
	{
		String vowels = "aeiouAEIOU";
		char arr[] = s.toCharArray();
		int i=0, j= s.length()-1;
		
		while(i<j)
		{
			while(i<j && vowels.indexOf(arr[i]) == -1)//8 == -1 ->FALSE, so don't do i++
				{
				i++;//if index of [i] is not a vowel, then it will return -1 and i++
				}
			while(i<j && vowels.indexOf(arr[j]) == -1)//-1 == -1 indesOf function rerurns -1 if character is not present
				{
				j--;
				}
			
			char temp = arr[i];
			arr[i] = arr[j];
			arr[j] = temp;
			
			i++;
			j--;
		}
		
		return new String(arr);
		
	}
	public static void main(String[] args) {
		LC_ReverseVowels vowel = new LC_ReverseVowels();
		System.out.println(vowel.reverseVowels("IceCream"));
		
	}

}
