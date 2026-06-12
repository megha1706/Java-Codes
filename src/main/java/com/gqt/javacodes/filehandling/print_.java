package com.gqt.javacodes.filehandling;

import java.util.ArrayList;

public class print_ {
	public class print_below {
		public static void main(String[] args) {
			ArrayList<Integer> al=new ArrayList<Integer>();
			al.add(100);
			al.add(50);
			al.add(150);
			al.add(25);
			al.add(467);
			al.add(1);
			al.add(98);
			System.out.println(al);
			System.out.println("-------------");
			for(Integer integer : al) {
				System.out.println(integer);
			}
		}
	}
}

