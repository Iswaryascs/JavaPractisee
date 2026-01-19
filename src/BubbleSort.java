import java.util.ArrayList;
import java.util.Collections;

public class BubbleSort {

	public static void main(String[] args) {
		int[] arr = {2,6,1,20,15};
		
		int n = arr.length;
		
		
		for(int i =0;i< n-1;i++)
		{
			for(int j =0;j<n-i-1;j++)
			{
				if(arr[j] > arr[j+1])
				{
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
		System.out.println("Sorted:");
		for(int num : arr)
		{
			System.out.println(num);
		}
		ArrayList<Integer> arrayList = new ArrayList<>();
		//List<Integer> arrList = Arrays.asList(10,40,20,60);
		arrayList.add(3);
		arrayList.add(10);
		arrayList.add(1);
		
		Collections.sort(arrayList);
		System.out.print(arrayList);
		Collections.sort(arrayList, Collections.reverseOrder());
		System.out.print(arrayList);
	}

}
