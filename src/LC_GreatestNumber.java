import java.util.ArrayList;
import java.util.List;

public class LC_GreatestNumber {
	public List<Boolean> kidWithCandies(int candies[], int extraCandies)
	{
		List<Boolean> result = new ArrayList<>();
		 int maxCandy =0;
		 
		 //Finding the greatest candy 
		 for(int candy : candies)
		 {
			 if(candy > maxCandy)
			 {
				 maxCandy = candy;
			 }
		 }
		 
		 for(int candy : candies)
		 {
			 if(candy+ extraCandies >= maxCandy)  
			 {
				  result.add(true);
			 }
			 else
			 {
				 result.add(false);
			 }
		 }
		return result;
	}

	public static void main(String[] args) {
		LC_GreatestNumber lc = new LC_GreatestNumber();
		
		int candies[]= {5,6,1,2,10};
		int extra = 5;
		System.out.println(lc.kidWithCandies(candies, extra));
		
	}

}
