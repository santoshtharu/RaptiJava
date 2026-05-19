class Student{
private String name;
private int id;
public void setName(String name){
this.name=name;
}
public String getName(){
return name;
}
public void setID(Integer id){
	this.id=id;
}
public Integer getID(){
	return id;
}
}

class EncapulationExample{
public static void main(String[] args){
Student s=new Student();
//s.setname("Binita");
//s.setname("Yamuna");
s.setName("Sita");
System.out.println("Name:"+s.getName());
s.setID(102);
System.out.println("ID is:"+s.getID());
}
}