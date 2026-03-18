package com.collectiondemo;

import java.util.ArrayList;
import java.util.Iterator;   //ArayList

public class ListEx {

	public static void main(String[] args) {

//		ArrayList<Integer> al=new ArrayList<Integer>();
//		al.add(101);
//		al.add(102);
//		al.add(103);
//		al.add(104);
//		al.add(105);
//		
//		System.out.println(al);
//		
//		Iterator<Integer> i=al.iterator();
//		
//		while(i.hasNext())
//		{
//			System.out.println(i.next());
//		}
		
		
//-------------------------------------------------------		
		
		ArrayList<Integer> al=new ArrayList<Integer>();
		al.add(101);
		al.add(102);
		al.add(103);
		al.add(104);
		al.add(105);
		
		System.out.println(al.contains(104));
		
		al.remove(0);
		System.out.println("Remove"+al);
		
		System.out.println(al.get(0));
		
		al.addFirst(101);
		System.out.println(al);
		
		al.addLast(105);
		System.out.println(al);
		
	}

}
