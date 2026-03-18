package com.collectiondemo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Stack;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Vector;

public class LinkedListEx {

	public static void main(String[] args) {

		
//		LinkedList<Integer> li=new LinkedList<Integer>();
//
//		li.push(101);
//		li.push(102);
//		li.push(103);
//		li.push(104);
//		li.push(105);
//		
//		System.out.println(li);
//		
//		li.poll();
//		
//		System.out.println(li);
//		
//		System.out.println(li.peek());
//
//		System.out.println(li);
//		
//		li.addFirst(100);
//		li.addLast(106);
//		System.out.println(li);
//		
//		Iterator<Integer> i=li.iterator();
//		
//		while(i.hasNext())
//		{
//			System.out.println(i.next());
//		}
//		
//		
//------------------------------------------------
		
//		Vector<Integer> v=new Vector<Integer>();
//		v.add(101);
//		v.add(102);
//		v.add(103);
//		v.add(104);
//		v.add(105);
//		
//		System.out.println(v);
//		
//		v.remove(0);
//		
//		System.out.println(v);
//		
//		System.out.println(v.get(1));
//
//		System.out.println(v);
//		
//		v.addFirst(100);
//		v.addLast(106);
//		System.out.println(v);
//		
//		Iterator<Integer> i=v.iterator();
//		
//		while(i.hasNext())
//		{
//			System.out.println(i.next());
//		}
		
		
		
//-----------------------------------------------------
//		
//		Stack<Integer> s=new Stack<Integer>();
//		s.push(101);
//		s.push(102);
//		s.push(103);
//		s.push(104);
//		s.push(105);
//		
//		System.out.println(s);
//		
//		s.remove(0);
//		
//		System.out.println("Remove"+s);
//		
//		System.out.println(s.peek());
//
//		System.out.println(s);
//		
//		s.addFirst(100);
//		s.addLast(106);
//		System.out.println(s);
//		
//		Iterator<Integer> i=s.iterator();
//		
//		while(i.hasNext())
//		{
//			System.out.println(i.next());
//		}
		
		
//--------------------------------------------------
		
		HashSet<String> hs=new HashSet<String>();
		hs.add("Om");
		hs.add("Divya");
		
		System.out.println("HashSet is:"+hs);
		
		hs.add("Ram");
		
		System.out.println(hs);
		
		
//-----------------------------------------------		
		
		
		LinkedHashSet<Integer> lhs=new LinkedHashSet<Integer>();

		lhs.add(101);
		lhs.add(102);
		lhs.add(103);
		lhs.add(104);
		lhs.add(105);
		System.out.println("LinkedHashSet is:"+lhs);
		
//-------------------------------------------------
		
		TreeSet<Integer> ts=new TreeSet<Integer>();
		ts.add(102);
		ts.add(104);
		ts.add(103);
		ts.add(101);
		ts.add(105);
		
		System.out.println("TreeSet is:"+ts);

//---------------------------------------------
		
		HashMap<Integer,String> hm=new HashMap<Integer,String>();
		hm.put(101,"om");
		hm.put(102,"ram");

		System.out.println(hm);
		
//--------------------------------------------------------
		
		TreeMap<Integer,String> tm=new TreeMap<Integer,String>();
		tm.put(101,"om");
		tm.put(102,"ram");
		tm.put(104,"sita");
		tm.put(103,"gita");

		System.out.println(tm);
		
//---------------------------------------------------------
		
		LinkedHashMap<Integer,String> lhm=new LinkedHashMap<Integer,String>();
		lhm.put(101,"om");
		lhm.put(102,"ram");
		lhm.put(103,"sita");
		lhm.put(104,"gita");
		lhm.put(105,"nita");

		

		System.out.println(lhm);
		

		
	}

}
