class A{
static int a = 35;
int b = 50;

	static void display(){
		System.out.println("This is static method.");
	}
	
	void ndisplay(){
		System.out.println("This non static method.");
	}

	public static void main(String[] mgrs){
		display(); // static method calling
		System.out.println("Static int variable a = "+a);\
		
		A obj = new A(); // object created 
		
		obj.ndisplay();
		System.out.println("Non static int variable b = "+obj.b);
		
	
	}

}