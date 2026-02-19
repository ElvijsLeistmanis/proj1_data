package datastr;

import java.awt.DefaultFocusTraversalPolicy;

public class MyArrayList {

	private final int DEFAULT_SIZE = 8;
	private char[] list;
	private int elementCount = 0;
	private int size = DEFAULT_SIZE;

	public MyArrayList() {
		list = new char[size];
	}
	
	public MyArrayList(int size) {
		if (size > 0) {
			list = new char[size];
		}
		
		list = new char[this.size];
	}

	private boolean isFull() {
		return (elementCount == size) ? true : false;
	}
	
	private boolean isEmpty() {
		return (elementCount == 0) ? true : false;
	}
	
	private int elementCount() {
		return elementCount;
	}
	
	public void resize() {
		int newSize = (elementCount < 100) ? (size * 2) : (int)(size * 1.5);
		
		char[] newList = new char[newSize];
		for (int i = 0; i < size; i++) {
			newList[i] = list[i];
		}
		
		list = newList;
		size = newSize;
		System.gc();
	}
}
