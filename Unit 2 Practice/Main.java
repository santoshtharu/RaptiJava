class Animal {
    String color = "White";
	void sound(){
		System.out.println("Animal sounds.");
	}
	Animal(){
		System.out.println("Animal Constructor.");
	}
	
}

class Dog extends Animal {
    String color = "Black";
	
	Dog(){
		super();
		System.out.println("Dog Constructor.");
	}
    void printColor() {
        System.out.println(color);        // child class variable
        System.out.println(super.color);  // parent class variable
		
    }
	void sound(){
		System.out.println("Dog sounds.");
		super.sound(); // parent method is calling
		
	}
}

public class Main {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.printColor();
		d.sound();
		//d.super();
    }
}