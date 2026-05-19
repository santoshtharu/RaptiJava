// types of inheritance 
// single inheritance
// multilevel, hierarchical, hybrid, multiple (interface) 
class Rapti{
	void display(){
		System.out.println("This is Rapti zone.");
	}
}
class Dang extends Rapti{
	void display1(){
		System.out.println("Dang lies under Rapti Zone!");
	}
}
class Ghorahi extends Dang{
	void display2(){
		System.out.println("Ghorahi is sub-metropolitan of Dang District.");
	}
}
class MultiLevelInheritance{
		public static void main(String[] args){
			Ghorahi gh = new Ghorahi();
			gh.display2();
			gh.display1();
			gh.display();
		}
}