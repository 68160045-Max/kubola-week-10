package lab10;

public class Person4 {
	String firstname;
	String lastname;
	int age;
	
	public Person4(String fn, String ln) {
		firstname = fn;
		lastname = ln;
	}

	public Person4(String fn, String ln, int a) {
		this(fn,ln);
		age = a;
	}

	public void show() {
		System.out.println("Name : " + firstname + " " + lastname + " Age : " + age);
	}
}
 class ShowInfo {

	public static void main(String[] args) {
		Person p1;
		Person p2;
		Person p3;

		p1 = new Person("nid", "kubola", 25);
		p2 = new Person("john", "peterson", 0);
		p3 = new Person("bob", "smith", 18);

		p1.show();
		p2.show();
		p3.show();
	}
}
