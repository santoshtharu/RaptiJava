//Queue

import java.util.*;
class QueueExample{
	public static void main(String args[]){
		Queue<String>student= new LinkedList<>();
		student.offer("Ram");
		student.offer("Hari");
		student.offer("Sita");
		student.offer("Gita");
		student.offer("Shyam");
		System.out.println("Student Queue:"+student);
		//check first element
		System.out.println(student.peek());
		//delete element
		System.out.println(student.poll());
		//after deleting one element,
		System.out.println("After deletion, student are:"+student);
	}
}	
		