package basics;
import java.util.Scanner;

public class ConditionalAndLoopingStatement {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter you Age");
		int age = scanner.nextInt();
		
		if(age >= 18) {
			System.out.println("You are a Adult");
		}else if(age >= 13) {
			System.out.println("You are a Teenager");
		}else {
			System.out.println("You are a child");
		}
	}
}
