package CollectionPractice;

import java.util.ArrayList;

public class ArrayListTest {

	public static void main(String[] args) {
		
		
		ArrayList ar = new ArrayList();
		
		ar.add(100);
		ar.add(200);
		ar.add("Test");
		ar.add('T');
		ar.add(12.36);
		ar.add(true);
		
		System.out.println(ar.size());
		System.out.println(ar.get(2));
		
		ArrayList<Integer> al = new ArrayList<Integer>();
		
		al.add(200);
		//al.add("Test");
		System.out.println(al.get(0));
		
		ArrayList<String> a1 = new ArrayList<String>();
	
		a1.add("Test New");
		a1.add("Newyork");
		a1.add("Tom");
		
		System.out.println(a1.size());
		System.out.println(a1.get(1));
		
	}

}
