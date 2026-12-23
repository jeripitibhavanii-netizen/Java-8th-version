package Oldversionofjava;
@FunctionalInterface
interface Message2{
	void show();
}
public class Functionalinterface {
	public static void main(String[] args) {
		Message2 m=new Message2() {
			public void show() {
				System.out.println("iam Bhavvi");
			}
		};
		m.show();
	}

}
