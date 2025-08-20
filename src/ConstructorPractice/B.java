package ConstructorPractice;

public class B extends A {


	public B(){
		
		super();
	
	}
	
	
	public B(int k){
		
		super(k);
		
	}
	
	public B(String l, int p){
		
		super(l,p);
		
	}
	
	public static void main(String[] args) {
		
		B b = new B();
		B b1 = new B(60);
		B b2 = new B("Tom", 60);
		
	}

}
