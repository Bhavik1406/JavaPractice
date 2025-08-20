package ConstructorPractice;

public class A {
	
	
	public A(){
		
		System.out.println("No Parameter Constructor");
		System.out.println("This is Testing Constructor");
		System.out.println("This is Testing new Constructor");
		
	}
	
	public A(int k){
		
		System.out.println("One paameter Constructor");
		System.out.println("K Value" +k);
	}
	
	public A(String s , int j){
		
		System.out.println("Two Parameter Constructor");
		System.out.println("User Name = " +s);
		System.out.println("User Age = " +j);
		
	}
	
	public static void main(String[] args) {
	
//		A a = new A();
//		A b = new A(10);
//		A c = new A("Tom",30);
	}

}
