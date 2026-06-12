package com.gqt.javacodes.filehandling;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Program2 {
	public static void main(String[]args) throws IOException {
		String p1="D:\\Filehandling\\Input.txt";
		String p2="D:\\Filehandling\\Output.txt";
		FileReader fr=new FileReader(p1);
		int temp;
		FileWriter fw= new FileWriter(p2);
		while((temp=fr.read())!=-1) {
			fw.write(temp);
			
		}
		fw.close();
		fw.close();
		
	}
}