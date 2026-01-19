
public class LC_PlaceFlower {
	
	public boolean flower(int[] flowerbed, int n)
	{
		int count =0;
		int len = flowerbed.length;
		
		for(int i =0; i<len;i++)
		{
			if(flowerbed[i]==0)
			{
				int prev = (i==0) ? 0 : (flowerbed[i-1]);//ternary operator- if else (i==0) no left neighbor, so we pretend it’s empty (0).
				int next = (i==len-1) ? 0 : (flowerbed[i+1]);//(i==len-1)no right neighbor, so we also treat it as empty (0).
		       
				if(prev ==0 & next ==0)
				{
					flowerbed[i] =1;
					count++;
					if(count>=n) return true;
				}
			}
		}
		
		return count>=n;
		
	}

	public static void main(String[] args) {
		LC_PlaceFlower pl = new LC_PlaceFlower();
		
		int[] flowerbed1 = {1,0,0,0,1};
		int n = 1;
		
		System.out.println(pl.flower(flowerbed1, n));
		
	}

}
