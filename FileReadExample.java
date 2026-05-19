import java.io.*;
class FileReadExample{
	public static void main(String args[]){
		try{
			File file = new File("myfile.txt");
			FileReader fr = new FileReader(file);
			BufferedReader br = new BufferedReader(fr);
			String line;
			
			while((line=br.readLine())!=null){
				System.out.println(line);
			}
		}
		catch(Exception e){
			System.out.println("Error "+e);
		}
	
	}
}