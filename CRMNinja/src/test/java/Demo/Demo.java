package Demo;



public class Demo {
	public static void main(String[] args)  {
	//Write a program to find the largest number in an array in Java
		
		String name="Hello! My Name is Sam123";
		
		int size=name.length();
		int count=1;
		
		for(int i=0; i<size;i++)
		{
			char ch=name.charAt(i);
			for(int j=i+1;j<size;j++)
			{
				char ch1=name.charAt(j);
				if(ch==ch1)
				{
					count++;
				}
			}
			System.out.println(ch);
			System.err.println(count);
		}
		
		
		
		

		}
		
	}
    

	


