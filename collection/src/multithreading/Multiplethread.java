/*/*Q1. Create Multiple Threads Using the Thread Class
Create a program to define a class NumberThread that extends the Thread class.
Requirements:
Create three thread objects.
First thread displays numbers from 1 to 10.
Second thread displays even numbers from 2 to 20.
Third thread displays odd numbers from 1 to 19.
Give each thread a different name.
Display the current thread name during execution.
Concepts: Thread class, start(), run(), setName(), getName().
*/

package multithreading;

class First extends Thread
{
	public void run()
	{
		for(int i=1;i<10;i++)
		{
			System.out.println(i);
		}
	}
}
class Second extends Thread
{
	public void run()
	{
		for(int i=0;i<20;i++)
		{
			if(i%2==0)
			{
				System.out.println(i);
			}
		}
		
	}
}
class Third extends Thread
{
	public void run()
	{
		for(int i=0;i<20;i++)
		{
			if(i%2!=0)
			{
				System.out.println(i);
			}
		}
	}
}

public class Multiplethread {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		First f=new First();
		Second s=new Second();
		Third t=new Third();
		
		f.setName("Numbers");
		s.setName("Even number");
		t.setName("Odd number");
		
		System.out.println("Thread name "+f.getName());
		f.start();
		f.join();
		System.out.println("Thread name "+s.getName());
		s.start();
		s.join();
		System.out.println("Thread name "+t.getName());
		t.start();
		t.join();
	
	}

}
