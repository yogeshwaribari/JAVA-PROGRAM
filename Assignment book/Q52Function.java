/*Q52.Even and Odd*/
import java.util.*;
class Q52Function
{
	public static void main(String x[])
	{
		Scanner xyz=new Scanner(System.in);
		System.out.println("Enter Number");
		int num=xyz.nextInt();
		checkEvenOdd(num);
	}
	static void checkEvenOdd(int n)
	{
		if(n%2==0)
		{
			System.out.println("Number is Even");
		}
		else
		{
			System.out.println("Number is Odd");
		}
	}
}