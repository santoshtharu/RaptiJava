// final class and final method

class Vehicle{ // final class does not have child class, hence  
				// final keyword is removed
	void runs(){
		// final method can not be override, hence final keyword
		// is removed. 
		System.out.println("Vehicle can run at high speed.");
	}
}

class Car extends Vehicle{
	void runs(){
		System.out.println("Car can run at high speed.");
	}
}
class FinalClassExample{
	public static void main(String args[]){
		Car c = new Car();
		c.runs();
	}
}
