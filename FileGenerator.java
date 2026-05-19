import java.io.*;

class FileGenerator{
	public static void main(String args[]){
		try{
			File file = new File("myfile.txt");
			FileWriter fw = new FileWriter(file);
			fw.write("This is my file created with java program.");
			fw.close();
		}
		catch(Exception e){
			System.out.println("Error "+e);
		}
	
	}
}