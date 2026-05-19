//upcasting and downcasting example
class Bird{
	void fly(){
		System.out.println("Birds can fly.");
		}
}
class Parrot extends Bird{
	void sounds(){
		System.out.println("Parrot makes good voice like human.");
	}
}

class UpDownCastingExample{
	public static void main(String args[]){
		Bird bird = new Parrot(); // Upcasting
		/*Parrot p = (Parrot) bird; // downcasting-unsafe
		bird.fly();
		p.fly();
		p.sounds();*/
		
		// safe-coding
		if(bird instanceof Bird){
		Parrot p = (Parrot) bird; // downcasting-safe coding
		p.fly();
		p.sounds();
		}
	}
}