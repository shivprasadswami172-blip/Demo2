package Demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class Array {

	public static void main(String[] args) {
		
//		System.out.println("Array");
//		System.err.println("Array");
		
		String [] array = new String  [2];
		array[0] = "abc";
		array[1] = "123";
		System.out.println(array[1]);
		objectTypeArray();
		

	}
	
	public static void objectTypeArray() {
		
		Object [] str =  new Object[3]; // Object type of array can hold any type of data type 
		str[0] = 123;
		str[1] = "123";
		str[2] = 12.3;
		ArrayList al =  new ArrayList(Arrays.asList(str));
		System.out.println(al);
		System.out.println(str[0] + "  " + str[1] + "  " + str[2]);
		
	
	}

}
