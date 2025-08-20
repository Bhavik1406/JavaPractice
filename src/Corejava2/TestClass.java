package Corejava2;

public class TestClass {

	public static void main(String[] args) {
		
		
		bmw b = new bmw();
		b.start();
		b.stop();
		b.design();
		b.color();
		b.engine();
		System.out.println("***********");
		
		Car c = new bmw();
		c.start();
		c.stop();
		c.color();
		c.engine();
		
		System.out.println("***********");
		
		Vihical v = new Car();
		v.start();
		v.color();
		v.engine();
		System.out.println("***********");
		
		Car c2 = new Car();
		c2.start();
		c2.stop();
		c2.color();
		c2.engine();
		
		
	
//		bmw c1= (bmw)new Car();
//		
//		c1.design();
//		c1.start();
//		c1.stop();
		
	}
	
	

}
