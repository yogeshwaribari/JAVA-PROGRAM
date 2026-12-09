/*Q33. Write a java program to print this pattern.
1 2 3 4 5
2 3 4 5 6
3 4 5 6 7
4 5 6 7 8
5 6 7 8 9
*/
class Q33pattern
{
	public static void main(String x[])
	{
		
		for(int i=1;i<=5;i++)
		{
			int n=i;
			for(int j=1;j<=5;j++)
			{
				System.out.print(n+" ");
				n=n+1;
			}
			System.out.println();
		}
	}
}