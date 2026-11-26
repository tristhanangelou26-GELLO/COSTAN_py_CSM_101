package costan;

import java.util.Scanner;

public class W4A1costan {
	static void tan_add(int a, int b) {
		System.out.println(a + b);
	}
	static void tan_sub(int a, int b) {
		System.out.println(a - b);
	}
	static void tan_mul(int a, int b) {
		System.out.println(a * b);
	}
	static void tan_div(int a, int b) {
		System.out.println(a / b);
	}	
	
	public static void main(String[] args) {
		Scanner gello = new Scanner(System.in);
		//menu 
		System.out.print("WELCOME TO CALCULATOR");
		System.out.print("\n Press (1) to add "
                + "\n Press (2) to subtract"
                + "\n Press (3) to multiply"
                + "\n Press (4) to Divide");
		
		System.out.print("\n YOUR OPERATION CHOICE: ");
		int tanchoice = gello.nextInt();
		gello.nextLine();
		
		//input in the menu
		System.out.print("your first number: ");
		int tan_a = gello.nextInt();
		
		System.out.print("your second number: ");
		int tan_b = gello.nextInt();
		
		System.out.print("RESULT: ");
		
		switch(tanchoice) {
		
		case 1:
			tan_add(tan_a, tan_b);
			break;
		case 2:
			tan_mul(tan_a, tan_b);
			break;
		case 3:
			tan_sub(tan_a, tan_b);
			break;
		case 4:
			if(tan_b != 0) {
			tan_div(tan_a, tan_b);
			}else {
				System.out.print("cannot be divided by ZERO!");
			}
			break;
			
		default:
			System.out.print("invalid choice!");
			break;
			
			
		
		}

		gello.close();
	}

}
