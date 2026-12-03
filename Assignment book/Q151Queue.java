/*151 Queue*/
import java.util.*;
class Q151Queue
{
	public static void main(String x[])
	{
		int q[]={10,20,30};
		int front=0;
		int rear=q.length-1;
		if((rear==-1 && front==0)||(front==(rear+1)))
		{
			System.out.println("Queue is empty");
		}
		else
		{
			for(int i=front;i<q.length;i++)
			{
				System.out.println(q[i]);
			}
		}
	}
}
