/*Q51 function add numbers*/
import java.util.*;
class Q51function
{
	public static void main(String x[])
	{
		Scanner xyz=new Scanner(System.in);
		System.out.println("Enter first number");
		int a=xyz.nextInt();
		System.out.println("Enter second number");
		int b=xyz.nextInt();
		add(a,b);
	}
	public static void add(int m,int n)
	{
		System.out.println("Sum is "+(m+n));
	}
}