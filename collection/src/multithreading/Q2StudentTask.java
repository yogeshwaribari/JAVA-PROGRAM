/*Q2. Create Multiple Threads Using Runnable
Create a class StudentTask that implements the Runnable interface.
Requirements:
Create three different Runnable objects.
First task displays student details.
Second task calculates the total marks of five subjects.
Third task calculates the percentage.
Execute all three tasks using separate Thread objects.
Display the name of each executing thread.
Concepts: Runnable interface, Thread constructor, dynamic polymorphism.
*/

package multithreading;
class StudentTask implements Runnable
{

	int task;
	
	public StudentTask(int task) {
		this.task=task;
	}
	@Override
	public void run() {
		System.out.println("Thread Name :"+Thread.currentThread().getName());
		
		if(task==1)
		{
			System.out.println("Student Details");
			System.out.println("Name: rahul");
			System.out.println("Roll no : 2");
			System.out.println("College : kce");
		}
		else if(task==2)
		{
			int m1=80,m2=50,m3=70,m4=99,m5=40;
			int tot=m1+m2+m3+m4+m5;
			System.out.println("Total Marks :"+tot);
		}
		else if(task==3)
		{
			int tota=400;
			double per=(tota/500.0)*100;
			System.out.println("Percentage :"+per+"%");
		}
		
	}
	
}
public class Q2StudentTask {
	
	public static void main(String[] args) throws InterruptedException {
		
		Runnable r1=new StudentTask(1);
		Runnable r2=new StudentTask(2);
		Runnable r3=new StudentTask(3);
		
		Thread t1=new Thread(r1);
		Thread t2=new Thread(r2);
		Thread t3=new Thread(r3);
		
		t1.setName("Stusents Details");
		t2.setName("Total Marks");
		t3.setName("Percentage");
		
		t1.start();
		t1.join();
		t2.start();
		t2.join();
		t3.start();
	
	}

}
