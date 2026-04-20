package basics;

public class DataTypes {
	public static void main(String[] args) {
		// Primitive Data Type
		
		//Integer Types
		byte age 			=	25; 			// 8-bit -128 to 127
		short year 			=	2024; 			// 16-bit -32,768 to 32767
		int population 		= 	10000000; 		// 32-bt ^31 to (2^31)-1
		long distancce 		=	1500000000L; 	// 64-bit -2^63 to (2^63)-1
		
		//Floating Point Types
		float price 		=	99.99f; 		// 32-bit decimal
		double pi			=	3.142859265359;	// 64-bit decimal
		
		//Character and Boolean
		char grade 			=	'A';			// Single Character
		boolean	isJavaFun	=	true;			// true or false
		
		// String (Reference Type)
		String name 		=	"Jacob Dennis";
		String message		=	"Learning Java is Awesome";
		
		System.out.println("Age		  	:	"+age);
		System.out.println("Name	  	:	"+name);
		System.out.println("Price in $	:	"+price);
		System.out.println("is Java Fun 	:	"+isJavaFun);
		System.out.println("Grade		:	"+grade);
		
		//Type Conversion
		int num =100;
		double numDouble = num;
		System.out.println("Int to Double:"	+numDouble);
	}
}
