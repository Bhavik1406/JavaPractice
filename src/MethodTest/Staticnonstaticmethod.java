package MethodTest;

public class Staticnonstaticmethod {
	
	String name = "TOM";
	static int age = 10;
	
	public static void main(String[] args) {

		sum();
		Staticnonstaticmethod.sum();
		
		System.out.println(age);
		System.out.println(Staticnonstaticmethod.age);
		
		Staticnonstaticmethod obj = new Staticnonstaticmethod();
		obj.mail();
		System.out.println(obj.name);
		
		obj.sum();
		
		System.out.println(obj.age);
		
	}

	public void mail(){
		
		System.out.println("This is mail Method");
		
	}

	public static void sum(){
		
		System.out.println("This is Static sum Method");
		
	}
}
