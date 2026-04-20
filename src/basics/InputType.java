package basics;
import java.util.Scanner;

public class InputType {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Please Enter You name:");
		String name = scanner.nextLine();
		System.out.println("Please Enter You age:");
		byte age = scanner.nextByte();
		System.out.println("Enter the Price of This Item");
		float price = scanner.nextFloat();
		System.out.println("Enter  you Gender (M/F)");
		char gender = scanner.next().charAt(0);
		System.out.println("Your Name is "+name);
		System.out.println("Your Age is "+age);
		System.out.println("The Price is "+price);

		System.out.println("Your Gender is "+gender);
	}
}
