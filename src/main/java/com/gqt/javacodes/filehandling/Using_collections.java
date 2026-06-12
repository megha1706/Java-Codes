package com.gqt.javacodes.filehandling;
import java.util.ArrayList;
import java.util.Collections;
public class Using_collections {
	public static void main(String[] args) {
		ArrayList<String>al=new ArrayList<String>();
		al.add("sachin");
		al.add("dhoni");
		al.add("virat");
		al.add("rohith");
		al.add("bumarah");
		System.out.println(al);
		System.out.println("---------");
		Collections.sort(al);
		System.out.println(al);
}
}
