package CollectionPractice;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListPractice {

	public static void main(String[] args) {

		LinkedList<String> ll = new LinkedList<String>();

		ll.add("Testing");
		ll.add("Selenium");
		ll.add("Automation");

		System.out.println(ll);

		ll.addFirst("New");
		ll.addLast("End");

		System.out.println(ll);

		ll.removeFirst();
		ll.removeLast();
		System.out.println(ll);

		// For loop
		System.out.println("***** For Loop *****");

		for (int i = 0; i < ll.size(); i++) {

			System.out.println(ll.get(i));
		}

		// For Each Loop
		System.out.println("***** For Each Loop *****");

		for (String str : ll) {

			System.out.println(str);
		}

		// While loop
		System.out.println("***** While Loop *****");

		int i = 0;

		while (i < ll.size()) {
			System.out.println(ll.get(i));
			i++;
		}

		// iterator
		System.out.println("***** Iterator *****");
		Iterator<String> it = ll.iterator();

		while (it.hasNext()) {
			System.out.println(it.next());

		}

	}

}
