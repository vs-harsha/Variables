package com.localvariable.staticvariable;

public class StaticVariable {
	
	static byte    a = 126;
	static short   b = 16;
	static int     c = 123456;
	static long    d = 7995133566L;
	static float   e = 12.80f;
	static double  f = 13.099d;
	static char    g = 'A';
	static boolean h = true;
	
	static byte    a1 ;
	static short   b1;
	static int     c1;
	static long    d1;
	static float   e1;
	static double  f1;
	static char    g1;
	static boolean h1;
	
	public static void main(String[] args) {
		
		System.out.println(" Printing Default Values  with Static By Using variablename ");
		System.out.println(a1 + "\n" +b1+"\n"+c1+""+d1+""+e1+""+f1+""+g1+"\n"+h1);
		System.out.println(" Printing By Using classname.variablename ");
		// By using classname in static variable we can print the values by this syntax (classname.variablename)
		System.out.println(StaticVariable.a);
		System.out.println(StaticVariable.b);
		System.out.println(StaticVariable.c);
		System.out.println(StaticVariable.d);
		System.out.println(StaticVariable.e);
		System.out.println(StaticVariable.f);
		System.out.println(StaticVariable.g);
		System.out.println(StaticVariable.h);
		System.out.println(" Printing  Values Using variablename in on Output-Statement "
				+ "in Single Line");
		System.out.println(a +"\n"+b+"\n"+c+"\n"+d+"\n"+e+"\n"+f+"\n"+g+"\n"+h+"\n");
		
	}
	
}
