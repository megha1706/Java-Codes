package com.gqt.javacodes.filehandling;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Program4 {
	public static void main(String[]args) throws IOException {
		String p1="D:\\Filehandling\\Input2.txt";
		String p2="D:\\Filehandling\\Output2.txt";
		
		FileInputStream fis= new FileInputStream(p1);
		BufferedInputStream bis= new BufferedInputStream(fis);
		int temp;
		FileOutputStream fos= new FileOutputStream(p2);
		BufferedOutputStream bos= new BufferedOutputStream(fos);
		while((temp=bis.read())!=-1) {
			bos.write(temp);
			
		}
		bos.close();
		bis.close();
		fos.close();
		fis.close();
		
	}

}



