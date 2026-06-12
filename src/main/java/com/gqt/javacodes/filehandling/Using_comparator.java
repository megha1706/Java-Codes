package com.gqt.javacodes.filehandling;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Using_comparator {
	public static void main(String[] args) {
		ArrayList<String>al=new ArrayList<String>();
		al.add("sachin");
		al.add("dhoni");
		al.add("virat");
		al.add("rohith");
		al.add("bumarah");
		System.out.println(al);
		System.out.println("---------");
		List<String> res=al.stream().sorted((s1,s2)->s1.compareTo(s2)).collect(Collectors.toList());
System.out.println(res);
}
}
