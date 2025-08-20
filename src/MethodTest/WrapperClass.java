package MethodTest;

public class WrapperClass {

	public static void main(String[] args) {
		
		String name = "100";
		
		System.out.println(name+20);
		
		int i = Integer.parseInt(name);
		
		System.out.println(i+20);
		
		String a = "120.54";
		
		System.out.println(a);
		
		double d = Double.parseDouble(a);
		System.out.println(d+10);
		
		int b = 10;
		
		String s = String.valueOf(b);
		
		System.out.println(s);
		
		String y = "100A"; // Number Format Exception For input string: "100A
		
		int p = Integer.parseInt(y);
		
		System.out.println(p);
		
		
	}

}
