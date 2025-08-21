package FinalKeywordProject;

public class Child extends Parent {
	void displayChild() {
		// x=99;   Error because final variable value cannot be change
		System.out.println("Value of x is..... "+x);
	}
}
