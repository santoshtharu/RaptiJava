// inheritance 
// extends, sub-class, parent class, super keyword, implements, overriding

// parent class 
class Animal{
	String name="Horse";
	void sound(){
		System.out.println("Animal sounds.");
	}
	Animal(){
		System.out.println("Animal constructor.");
	}
}

// child class

class Horse extends Animal{
	String color = "White";
	void sound(){
		System.out.println("Horse makes sound.");
		System.out.println("This name comes through super keyword "+super.name);
	}
	Horse(){
		System.out.println("Horse constructor.");
		super();
	}
	
}

class InheritanceExample{
	public static void main(String args[]){
		Horse h = new Horse();
		System.out.println(h.name);
		System.out.println(h.color);
		h.sound();
		
	}
}