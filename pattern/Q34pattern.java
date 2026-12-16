/*Q34. Write a java program to print this pattern.
1
2 3
4 5 6
7 8 9 10
11 12 13 14 15
*/
class Q34pattern
{
	public static void main(String x[])
	{
		int num=1;
		for(int i=0;i<=5;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(num+" ");
				num++;
			}
			System.out.println();
		}
	}
}