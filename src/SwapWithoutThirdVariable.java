import java.util.Scanner;

public class SwapWithoutThirdVariable {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the number a: ");//2
		int a = scanner.nextInt();
		System.out.println("Enter the number b: ");//3
		int b = scanner.nextInt();
		
		a= a+b; //5
		b= a-b; //2
		a= a-b;
		
		System.out.println("After Swapping a = "+a+" b= "+b);

	}

}
