/*Q36. calculate the total number of characters present*/
import java.util.*;
class Q36String 
{
	public static void main(String x[])
	{
		Scanner xyz=new Scanner(System.in);
		System.out.println("Enter String ");
		String str=xyz.nextLine();
		
		//int cnt=str.length();
		//System.out.println("Total Char :"+cnt);
		int cnt=0;
		for(int i=0;i<str.length();i++)
		{
			cnt++;
		}
		System.out.println("Total Character :"+cnt);
	}
}