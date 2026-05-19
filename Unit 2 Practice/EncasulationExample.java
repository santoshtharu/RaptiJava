// private id, name, marks (0-100)
// use set and get method
class EncasulationExample{
	
	public static void main(String args[]){
			Student s = new Student();
			s.setId(10);
			System.out.println(s.getId());
			System.out.println("Disco Dohori ");
	}
	
}
class Student{
	private int id;
	
	public void setId(int id){
		this.id = id;
	}
	public int getId(){
		return id;
	}
}
