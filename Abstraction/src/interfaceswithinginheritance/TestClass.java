package interfaceswithinginheritance;

public class TestClass implements I3 {

	@Override
	public void m2() {
		System.out.println("I2 implemented method");

	}

	@Override
	public void m1() {
		System.out.println("I1 implemented method");

	}

	@Override
	public void m3() {
		System.out.println("I3 implemented method");

	}

	public void m4() {
		System.out.println("testClass m4 method");
	}

	public static void main(String[] args) {

		System.out.println("==I1===");
		I1 i1 = new TestClass();
		i1.m1();
		System.out.println(i1.x);
		System.out.println("==I2===");
		I2 i2 = new TestClass();
		i2.m1();
		i2.m2();
		System.out.println(i2.y);
		System.out.println("==I3===");
		I3 i3 = new TestClass();
		i3.m1();
		i3.m2();
		System.out.println(i3.z);
		// All unterfaces + class
		System.out.println("==TestClass===");
		TestClass testClass = new TestClass();
		testClass.m1();
		testClass.m2();
		testClass.m3();
		testClass.m4();
	}

}
