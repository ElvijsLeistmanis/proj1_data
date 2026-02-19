package datastr;

public class MyArrayList {

	private char[] list;
	private int elementCount = 0;
	private int size;
	private final int DEFAULT_SIZE = 8;

	public MyArrayList() {
		this.size = DEFAULT_SIZE;
		list = new char[DEFAULT_SIZE];
	}
	
	public MyArrayList(int size) {
		if (size < 1) {
			this.size = DEFAULT_SIZE;
			list = new char[DEFAULT_SIZE];
			return;
		}
		this.size = size;
		list = new char[size];
	}

	public boolean isFull() {
		
	}
}
