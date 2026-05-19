// built-in package

import java.util.Scanner;

class UserInputExample{
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		String name;
		int age;
		
		System.out.println("Enter your name: ");
		name = input.nextLine();
		System.out.println("Enter your age: ");
		age = input.nextInt();
		
		System.out.println("Your Name is = "+name);
		System.out.println("Your age is = "+age);
	
		
	
	}

}
