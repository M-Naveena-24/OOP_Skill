package prgs;

public class Wrapperclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Autoboxing
		Integer a = Integer.valueOf(30);
		int i = a.intValue();
		int j = a;
		System.out.println(a + " " + i + " " + j);
		
		//Unboxing
		int b = 20;
		Integer m = Integer.valueOf(b);
		Integer n = b;
		System.out.println(b + " " + m + " " + n);
	}
}
