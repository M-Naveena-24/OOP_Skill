package prgs;
import java.util.Scanner;
public class Narrowingtypeconversion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number ");
		double a = sc.nextDouble();
		int b = (int)a;
		System.out.println("double value a = " + a);
		System.out.println("int value b = " + b);
		sc.close();
	}
}
