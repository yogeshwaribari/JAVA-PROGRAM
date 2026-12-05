/*Consumer employee data*/
import java.util.*;
import java.util.function.*;

class Employee
{
	private int id;
	private String name;
	private int sal;
	
	Employee(int id,String name,int sal)
	{
		this.id=id;
		this.name=name;
		this.sal=sal;
	}
	public int getId()
	{
		return id;
	}
	public String getName()
	{
		return name;
	}
	public int getSal()
	{
		return sal;
	}
}
class QConsumerEmployeeData
{
	public static void main(String x[])
	{
		/*
		List<Employee> l=List.of(new Employee(1,"ram",50000),new Employee(2,"shyam",30000),
		new Employee(3,"ganesh",10000));
		Consumer<Employee> c=new Consumer<>(){
		public void accept(Employee e)
		{
			System.out.println(e.getId()+" "+e.getName()+" "+e.getSal());
		}
		};
		l.forEach(c);
		*/
		
		
		List.of(new Employee(1,"ram",50000),new Employee(2,"shyam",30000),
		new Employee(3,"ganesh",10000)).forEach((Employee e) -> System.out.println(e.getId()+" "+e.getName()+" "+e.getSal()));
	}
}