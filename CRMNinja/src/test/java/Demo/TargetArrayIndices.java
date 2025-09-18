package Demo;



public class TargetArrayIndices {

   //Write a program to Se
	
	public static void main(String[] args)  {
		//Given an array {6, 8, 11, 6, 7, 18} and a target sum of 17, write a program to find the indices of any two elements whose sum equals the target.
		
		int [] a= {6,8,11,6,7,18};
		int target=17;
		int size=a.length;
		
		for (int i=0; i<size;i++)
		{
			for(int j=i+1;j<size;j++)
			{
				int temp=a[i]+a[j];
				if(temp==target)
				{
					System.out.println(a[i]+"    "+a[j]);
					//return;
				}
			}
		}
	
		

		}
		
	}
    

	


