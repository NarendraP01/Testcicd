package Basics;

public class AString {

	
	public static void astring1()
	{
		String str = "Hello";
		str.concat("World");
		System.out.println(str);
	}
	
	public static void astringbuilder() // Its locked and thread safe
	{
		StringBuilder str = new StringBuilder();
		str.append("Hello");
		str.append("World_Builder");
		System.out.println(str);
	
	}
	
	public static void astringbuffer() // Not Thread safe
	{
		StringBuffer str = new StringBuffer();
		str.append("Hello");
		str.append("World_Buffer");
		System.out.println(str);
	}
	
	public static void main(String[] args) {
	
	astring1();
	astringbuffer();
	astringbuilder();
	}
}
