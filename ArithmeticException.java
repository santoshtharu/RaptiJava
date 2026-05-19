/// user-defined / custom exception handling = Arithmetic Operation

class ArithmeticException{
	static void divOperation(int a, int b) throws Exception{
		if(b==0){
			throw new Exception("You can't divid any number by zero.");
		}
		else{
			System.out.println("Result of "+ a +"/ "+ b +" is = " + a/b);
		}
	}
	
	public static void main(String args[]) throws Exception{
		divOperation(12,0);
	}
}

