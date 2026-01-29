package com.Coforge.Constructor;

public class C_01_Constructor {
	
	public C_01_Constructor() {
		System.out.println("This is a constructor block.");
		
	}
	public void method() {
		System.out.println("This is method block.");
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C_01_Constructor obj = new	C_01_Constructor();
			obj.method();
		}
	}


