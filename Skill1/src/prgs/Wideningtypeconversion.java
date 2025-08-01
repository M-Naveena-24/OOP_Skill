package prgs;
import java.util.Scanner;
public class Wideningtypeconversion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a;
		System.out.print("Enter a number ");
		a = sc.nextInt();
		long b = a;
		float c = a;
		System.out.println("int value a = " + a);
		System.out.println("long value b = " + b);
		System.out.println("double value c = " + c);
		sc.close();
	}
}
