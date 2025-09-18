package Demo;

public class SeprateCharDigit {

	public static void main(String[] args) {
		// Seprate char & digit
		String main="Hell8W7o4rld";
		System.out.println(main);
		
		String chara="";
		String digit="";
		
		
		int size=main.length();
		
	for(int i=0; i<size;i++)
	{
		char ch=main.charAt(i);
		if(Character.isLetter(ch))
		{
			chara=chara+ch;
		}
		else if(Character.isDigit(ch))
		{
			digit=digit+ch;
		}
	}
	System.out.println(chara);
	System.out.println(digit);

	}

}
