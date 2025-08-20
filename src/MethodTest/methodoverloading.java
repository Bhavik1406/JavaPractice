package MethodTest;

public class methodoverloading {
	
	public static void main(String []arg){
		
		methodoverloading obj = new methodoverloading();
		obj.sum();
		obj.sum(10);
		obj.sum(10, 20);
		obj.sum("testing");
	}	
	
	
	public void sum(){
		
		System.out.println("Method1 without argument ");
		
	}

	public void sum(int a){
		
		System.out.println("Method2 with one Argument --->" +a);

	}
	
	public void sum(int a, int b){
		
		System.out.println("Method3 with two Argument --->" +(a*b));
		System.out.println(a+b);
		
	}
	
	public void sum(String a){
		
		System.out.println("Method4 with one Argument");
		System.out.println(a);
	}
}
