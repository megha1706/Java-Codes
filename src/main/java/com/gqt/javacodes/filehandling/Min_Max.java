//compares character by character 
package com.gqt.javacodes.filehandling;
import java.util.ArrayList;
public class Min_Max {
	public static void main(String[] args) {
		ArrayList<String>al=new ArrayList<String>();
		al.add("sachin");
		al.add("dhoni");
		al.add("virat");
		al.add("rohith");
		al.add("bumarah");
		System.out.println(al);
		System.out.println("---------");
		String min=al.stream().min((s1,s2)->s1.compareTo(s2)).get();
		System.out.println("the min valued string is=" +min);
		System.out.println("------------");
		String max=al.stream().max((s1,s2)->s1.compareTo(s2)).get();
		System.out.println("the max valued string is=" +max);
}
}
