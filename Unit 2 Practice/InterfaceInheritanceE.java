// inheritance using implements keyword

interface Animal{
	String color = "Black";
	void display();
	
}
interface A{
	void see();
}

class Dog implements Animal, A{
	public void display(){
		System.out.println("Dogs has four legs and one tail.");
	}
	void sound(){
		System.out.println("Dog barks.");
	}
	public void see(){
		System.out.println("A sees.");
	}
}
class InterfaceInheritanceE{
	public static void main(String args[]){
		Dog d = new Dog();
		System.out.println("Animal color "+d.color);
		d.display();
		d.sound();
		d.see();
	}
}
