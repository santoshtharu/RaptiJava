// try-catch, try-catch-finally, try-finally

import java.io.*;
class FException{
	public static void main(String args[]){
		try{
			System.out.println("Enter your name: ");
			InputStreamReader input = new InputStreamReader(System.in);
			BufferedReader br = new BufferedReader(input);
			System.out.println("Hello "+br.readLine());
		}
		catch(Exception e){
			System.out.println("Exception "+e);
		}
		finally{
		
		System.out.println("This code always runs.");
		
		}
	
	}

}
