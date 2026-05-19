// hierarchical inheritance 
class Car{
	void engine(String carName, String engineNumber){
		System.out.println(carName + "has engine Number "+engineNumber);
	}
}

class BMW extends Car{
	void display(){
		System.out.println("This is BMW Car:");
	}
}

class Marceedes extends Car{
	void display(){
		System.out.println("This is Marceedes car: ");
	}
}
class HierarchicalInheritance{
	public static void main(String args[]){
		BMW b = new BMW();
		Marceedes m = new Marceedes();
		b.display(); b.engine("BMW","BMW76863874");
		m.display(); m.engine("Marceedes","MRCDS6789");
		}
}