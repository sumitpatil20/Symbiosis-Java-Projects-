package com.app;

import java.util.LinkedList;

public class LinkedListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    LinkedList<Integer> li = new LinkedList<Integer>();
    li.add(10);
    li.add(20);
    li.add(30);
    li.add(40);
    li.add(50);
    System.out.println(li);
    li.addFirst(5);
    li.addLast(60);
    System.out.println(li);
    System.out.println(li.size());
    System.out.println(li.get(3));
    //li.clear();
    System.out.println(li.contains(5));
    System.out.println(li.getFirst());
    System.out.println(li.getLast());
    System.out.println(li.isEmpty());
    System.out.println(li.offer(0));
    System.out.println(li.pop());
    System.out.println(li.peek());
    System.out.println(li.reversed());
    
    }

}
