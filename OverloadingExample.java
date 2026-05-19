// Overloading = same method with different parameters within same class

class OverloadingExample{
	static int addNumber(int first, int second){
		return first+ second;
	}
	static String addNumber(String a, String b){
		return a+b;
	}
	static double addNumber(double first, double second){
		return first + second;
	}
	
	public static void main(String args[]){
		System.out.println("int addNumber result: "+addNumber(20,45));
		System.out.println("String addNumber result: "+addNumber("12 ","15"));
		System.out.println("double addNumber result: "+addNumber(2.5,3.6));
	}
}