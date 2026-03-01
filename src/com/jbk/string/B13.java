package com.jbk.string;

public class B13 {

	public static void main(String[] args) {

		String data = "Java,Python Testing";
		
		String[] result = data.split(",");
		
		System.out.println(result[0]);
		System.out.println(result[1]);
		System.out.println(result[2]);

	}

}