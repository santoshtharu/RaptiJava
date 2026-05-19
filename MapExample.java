// Map Example
import java.util.*;

class MapExample{
	public static void main(String args[]){
		Map<Integer, String> student = new HashMap<>();
		
		student.put(101, "Dipika");
		student.put(102, "Binita");
		student.put(103, "Prabisha");
		student.put(104, "Johny");
		
		System.out.println(student);
		
		//print using loop
		for (int key:student.keySet()){
			System.out.println(key+"\t"+student.get(key));
			
		}
		System.out.println(student.keySet());//print only keys
		System.out.println(student.values());//printonly values
		
		System.out.println(student.containsKey(102));//if 102 is present
		//it will print true
		
		
		
	}
}