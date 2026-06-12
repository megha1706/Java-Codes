package com.gqt.javacodes.filehandling;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Program1 {
	public static void main(String[]args) throws IOException {
		String p1="D:\\Filehandling\\Input3.txt";
		String p2="D:\\Filehandling\\Output3.txt";
		FileInputStream fis=new FileInputStream(p1);
		int temp;
		FileOutputStream fos=new FileOutputStream(p2);
		while((temp=fis.read())!=-1) {
			fos.write(temp);
			
		}
		fos.close();
		fis.close();
		
	}
}
