package Demo;



public class ReverseString {

   //Write a program to reverse a string.
	
	public static void main(String[] args) {
		String main="Hello World";
		
		int size=main.length();
		//System.out.println(size);
		String rev="";
		
		for(int i=(size-1);i>=0;i--)
		{
			rev=rev+main.charAt(i);
		}
		System.out.println(main);
		System.out.println(rev);
	}
    
}
	


