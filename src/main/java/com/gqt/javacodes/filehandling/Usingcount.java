package com.gqt.javacodes.filehandling;
import java.util.ArrayList;
public class Usingcount {
	public static void main(String[] args) {
		ArrayList<String>al=new ArrayList<String>();
		al.add("sachin");
		al.add("dhoni");
		al.add("virat");
		al.add("rohith");
		al.add("bumarah");
		System.out.println(al);
		System.out.println("---------");
		long count=al.stream().filter(s ->s.length()==5).count();
		System.out.println(count);
}
}



