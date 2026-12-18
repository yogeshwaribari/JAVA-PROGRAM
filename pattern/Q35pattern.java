/*Q35. Write a java program to print this pattern.
5 4 3 2 1
  4 3 2 1
    3 2 1
      2 1
        1  
upar ka question solve kar rahi thi ban gaya ye 
5 4 3 2 1
4 3 2 1
3 2 1
2 1
1		*/
class Q35pattern
{
	public static void main(String x[])
	{
		for(int i=0;i<=5;i++)
		{
			
			int num=5-i;
			for(int j=num;j>=1;j--)
			{
					System.out.print(j+" ");
			}
			
			System.out.println();
			
			//incomplete 
		}
	}
}