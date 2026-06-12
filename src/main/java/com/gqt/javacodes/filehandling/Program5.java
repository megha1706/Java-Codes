package com.gqt.javacodes.filehandling;

import java.io.File;
import java.io.IOException;

public class Program5 {

	public static void main(String[] args) throws IOException {
		String p1="D:\\Filehandling\\File1.txt";
		File f1= new File(p1);
		System.out.println(f1.exists());//checks if the file in the path is present or not
		System.out.println(f1.canExecute());//checks if the file is have execute rights or not
		System.out.println(f1.canWrite());//checks if the file is have write access or not
		System.out.println(f1.canRead());//checks if the file is have read rights or not
		System.out.println(f1.getAbsoluteFile());//display the file path
		System.out.println(f1.getCanonicalPath());//display the file path
		System.out.println(f1.getFreeSpace());//display the space unallocated in bytes
		System.out.println(f1.getName());//display the file name
		System.out.println(f1.getParent());//Display the root path
		System.out.println(f1.getPath());//Display the file path
		System.out.println(f1.getTotalSpace());//display the total space available in bytes
		System.out.println(f1.getUsableSpace());//display the usable space
		System.out.println(f1.hashCode());//unique value for the file object
		System.out.println(f1.isAbsolute());//checks if it is absolute pqath
		System.out.println(f1.isDirectory());//checks if the path points to the directory or not
		System.out.println(f1.isFile());//checks if the path is a file or not
		System.out.println(f1.isHidden());//checks if the path points to the hidden file
		File f2 = new File("D:\\Filehandling\\Hidden.txt");
		System.out.println(f2.isHidden());
		System.out.println(f1.lastModified());//last modified value in terms of long
		System.out.println(f1.length());//prints the total number of characters in the form of long
		//File f2=new File("D:\\Filehandling\\Hidden.txt");
		//System.out.println(f1.renameTo(f3));
		//System.out.println(f1.exits());
	}
}
	
