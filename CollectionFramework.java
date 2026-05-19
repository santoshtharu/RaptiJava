// Collections Framework 
import java.util.*;
class CollectionFramework{
	public static void main(String args[]){
		List<String> student = new ArrayList<>();
		student.add("Bimala");
		student.add("Binita");
		student.add("Samir");
		student.add("Basanti");
		student.add("Dipika");
		student.add("Prabisha");
		System.out.println(student);
		System.out.println("Print using for each loop ");
			
		for(String i: student){
			System.out.println(i);
		}
		
		Collections.sort(student);
		System.out.println("After sorting: student names are:"+student);
		
		Collections.reverse(student);
		System.out.println("Reverse Order: "+student);
	}
}


