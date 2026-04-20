package basics;
import java.util.Scanner;
public class SwitchStatement {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter day number (1-7):");
		//char day = scanner.next().charAt(0);
		//System.out.println("Entered Day is"+day))\;
		int day = scanner.nextInt();
		
		switch(day) {
		case 1: System.out.println("The Given Day is Monday");
				break;
		case 2: System.out.println("The Given Day is Tuesday");
				break;
		case 3: System.out.println("The Given Day is Wednesday");
				break;
		case 4: System.out.println("The Given Day is Thursday");
				break;
		case 5: System.out.println("The Given Day is Friday");
				break;
		case 6: System.out.println("The Given Day is Saturday");
				break;
		case 7: System.out.println("The Given Day is Sunday");
				break;
		default: System.out.println("Invalid Day Number Given");
				break;
		}
		
		/*String dayName = switch (day) {
			case 1 -> "Monday";
			case 2 -> "Tuesday";
			case 3 -> "Wednesday";
			case 4 -> "Thursday";
			case 5 -> "Friday";
			case 6 -> "Saturday";
			case 7 -> "Sunday";
			default -> "Invalid Day";
		};
		System.out.print("Day: "+dayName);*/
		
	}
}
