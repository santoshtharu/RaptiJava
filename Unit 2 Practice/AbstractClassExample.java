// abstract class and abstract method
abstract class Car{
	abstract void engine(); // abstract method, no body
	void display(){ // concrete method, having body
		System.out.println("This car is Silver color.");
	}
	
}

class BMW extends Car{
	void engine(){
		System.out.println("BMW engine specification:");
	}
}

class AbstractClassExample{
	public static void main(String args[]){
		BMW bmw = new BMW();
		bmw.engine();
		bmw.display();
	}
}
