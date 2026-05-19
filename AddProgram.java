//parameterized constructor
class AddProgram{
AddProgram(int first, int second){
int result=first+second;
System.out.println("Sum of"+first+"and"+second+" is "+result);
System.out.println("This is parameterized constructor");
}
public static void main(String args[]){
new AddProgram(10,20);
}
}