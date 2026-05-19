import java.util.Scanner;

class ATMProgram{
	public static void main(String args[]){
		final int atmpin=9876;
		double balance=10000;
		Scanner input = new Scanner(System.in);
		System.out.println("Enter your pin number:");
		int mypin=input.nextInt();
		
		if(atmpin == mypin){
			System.out.println("Welcome into ATM Program!");
			
			while(true){
					System.out.println("Select one option: ");
					System.out.println("1. Check Balance");
					System.out.println("2. Deposit");
					System.out.println("3. Withdraw");
					System.out.println("4. Exit");
					int choice = input.nextInt();
					switch(choice){
						case 1:
							System.out.println("Your current balance is: "+balance);
						break;
						case 2:
							System.out.println("Enter Amount to deposit: ");
							double depositAmount = input.nextDouble();
							if(depositAmount>=1000){
								balance = balance + depositAmount;
								System.out.println("Congarat! Your new balance is "+balance);
							}
							else{
								System.out.println("Please, enter amount more than 1000.");
							}
						break;
						case 3:
							System.out.println("Enter Amount to withdraw: ");
							
						break;
						case 4:
							System.exit(0);
						break;
						default:
							System.out.println("Invalid Choice!");
						break;
					}
			}
			
		}
		else{
			System.out.println("Try Again, Thank you!");
		}
	  
	}
}
