/*Q6. Create an Employee class containing id, name, department, and salary. Given a list of employees, 
 * sort the list using the following rules: 1. Sort by salary in descending order. 2. If salaries are equal, sort by name
 *  in ascending alphabetical order. 3. If both salary and name are equal, sort by employee ID in ascending order.
 *   Requirements: • Implement Comparable<Employee> for sorting by employee ID. • Use a Comparator<Employee> for the 
 *   required multi-level sorting. • Demonstrate the difference between Comparable and Comparator.
 *    • Display the employee list before and after sorting. */
package exam;
import java.util.*;

class Employee implements Comparable<Employee>
{

	int id;
	String name;
	String dept;
	int sal;
	
	Employee(int id,String name,String dept,int sal)
	{
		this.id=id;
		this.name=name;
		this.dept=dept;
		this.sal=sal;
	}
	@Override
	public int compareTo(Employee o) {
		// TODO Auto-generated method stub
		if(id<o.id)
		{
			return -1;
		}
		else if(id>o.id)
		{
			return 1;
		}
		else
		{
		return 0;
		}
	}
	void data()
	{
		System.out.println(id+" "+name+" "+dept+" "+sal);
		
	}
	
}

public class Q6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner xyz=new Scanner(System.in);
		ArrayList <Employee> a=new ArrayList<>();
		System.out.println("Enter number of employee ");
		int n=xyz.nextInt();
		System.out.println("Enter employee Data");
		for(int i=0;i<n;i++)
		{
			System.out.println("Enter id ");
			int id=xyz.nextInt();
			System.out.println("Enter name ");
			String name=xyz.next();
			System.out.println("Enter dept ");
			String dept=xyz.next();
			System.out.println("Enter salary ");
			int sal=xyz.nextInt();
			a.add(new Employee(id,name,dept,sal));
			}
		System.out.println("Employee Data ");
		for(Employee e:a)
		{
			e.data();
		}
		
	}

}
