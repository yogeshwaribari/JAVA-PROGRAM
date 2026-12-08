/*Q38. count total consonants in a string */
import java.util.*;
class Q38String
{
	public static void main(String x[])
	{
		Scanner xyz=new Scanner(System.in);
		System.out.println("Enter String");
		String str=xyz.nextLine();
		int cnt=0;
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			if(ch!='a' || ch!='i'||ch!='o'||ch!='u'||ch!='e')
			{
				cnt++;
			}
		}
		System.out.println("consonants are "+cnt);
	}
}