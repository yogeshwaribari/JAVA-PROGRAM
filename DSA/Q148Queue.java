/*148 Queue */
import java.util.*;
class Q148Queue
{
	public static void main(String x[])
	{
		int q[]=new int[5];
		int front=0;
		int rear=-1;
		do{
			Scanner xyz=new Scanner(System.in);
			System.out.println("1.Enqueue");
			System.out.println("2.Dequeue");
			System.out.println("3.Exit");
			System.out.println("Enter your choice");
			int ch=xyz.nextInt();
			switch(ch)
			{
				case 1:
				if(rear==(q.length-1))
				{
					System.out.println("Queue is full");
				}
				else
				{
					System.out.println("Enter data for queue");
					int val=xyz.nextInt();
					rear=rear+1;
					q[rear]=val;
					System.out.println("Data Inserted");
				}
				break;
				
				case 2:
				if((rear==-1 && front==0)||(front==rear+1))
				{
					System.out.println("Queue is Empty");
				}
				else{
					int value=q[front];
					front=front+1;
					System.out.println("Delete data for queue "+value);
				}
				break;
				case 3:
				System.exit(0);
				default :
				System.out.println("Wrong choice");
			}
		}while(true);
	}
}