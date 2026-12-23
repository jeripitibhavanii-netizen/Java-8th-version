package Oldversionofjava;
interface Message3{
	void show();
}
public class Functionalwithlamdaexpression {
	public static void main(String[] args) {
		Message3 m=()->{
			System.out.println("Hello");
		};
		m.show();
	}

}
