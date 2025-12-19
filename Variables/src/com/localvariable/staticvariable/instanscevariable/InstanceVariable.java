package com.localvariable.staticvariable.instanscevariable;

public class InstanceVariable {
	byte    a;
	short   b = 35;
	int     c;
	long    d;
	float   e;
	double  f;
	char    g;
	boolean h;
	public static void main(String[] args) {
		InstanceVariable local = new InstanceVariable();
		
		InstanceVariable local1 = new InstanceVariable();
		
		InstanceVariable local6 = new InstanceVariable();
		local.a = 126;
		System.out.println(local.b);
		local.b = 10;
		System.out.println(local.b + " : Re-Assigned the value in mainMethod ");
		System.out.println(" ");
		local1.c=1234567;
		local.d=1345623456789234l;
		local.e=12.487f;
		local6.f=124.3456d;
		local.g='&';
		local.h = true;
		
		System.out.println(local.a + "\n" + local1.c + "\n" + local.d + "\n" + local.d + 
				           "\n" + local.e + "\n" + local6.f + "\n" + local.g + "\n" + local.h + "\n");
		
	}
}
