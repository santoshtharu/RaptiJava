// multiple inheritance, not possible through extends keyword
// instance is used as parent, and implements is used for multiple inheritance
// hybrid

interface Engine{
	void configuration(); // method is public by dafault
	void implementationDetail();
}

interface Manufacturer{
	void displayManufacturer();
}
class Car{
	void display(String carName){
		System.out.println("Car Brand "+carName);
	}
}
class BMW extends Car implements Engine, Manufacturer{
	public void configuration(){
		System.out.println("Configuration details of BMW.");
	}
	public void implementationDetail(){
		System.out.println("Implementation detail of BMW.");
	}
	public void displayManufacturer(){
		System.out.println("Manufacturer of BMW is ");
	}
}
class HybridInheritance{
	public static void main(String args[]){
		BMW bm = new BMW();
		bm.display("BMW"); bm.configuration(); bm.implementationDetail(); 
		bm.displayManufacturer();
	}
}

