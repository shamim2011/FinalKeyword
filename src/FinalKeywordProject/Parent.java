package FinalKeywordProject;

public class Parent {
	final int x=10;
	void displayParent() {
		// x=90;  Error because final variable value cannot be change
		System.out.println("Value of x is --> "+x);
	}
}
