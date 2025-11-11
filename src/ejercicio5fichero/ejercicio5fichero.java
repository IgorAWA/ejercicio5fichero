package ejercicio5fichero;
import java.io.*;
import java.util.Scanner;

public class ejercicio5fichero {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		File file=null;
		File file1=null;
		FileReader reader=null;
		FileWriter writer=null;
		BufferedReader buffer=null;
		PrintWriter pw=null;
		try {
			file=new File("C:\\fichero\\fichero5.txt");
			file1=new File("C:\\fichero\\fichero6.txt");
			writer=new FileWriter(file1);
			pw=new PrintWriter(writer);
			reader=new FileReader(file);
			buffer=new BufferedReader(reader);
			String linea=buffer.readLine();
			while(linea!=null) {
				linea=linea.replace("a","*");
				String frase=linea;
				pw.println(frase);
				linea=buffer.readLine();
			}
			writer.close();
			pw.close();
			reader.close();
			buffer.close();
		}catch(Exception e){
			e.printStackTrace();
		}
		sc.close();


	}

}
