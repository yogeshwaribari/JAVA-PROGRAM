/*Predicate Employee Data*/
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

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
class QPredicateEmployeeData
{
	public static void main(String x[])
	{
		//Employee e0=new Employee(1,"ram",20000);
		//Employee e1=new Employee(2,"shyam",4000);
		//Employee e2=new Employee(3,"ganesh",15000);
		//List<Employee> list=Arrays.asList(new Employee(1,"ram",20000),new Employee(2,"shyam",4000),new Employee(3,"ganesh",15000));
		//Stream<Employee> s1=list.stream();
		//Predicate<Employee> p=(Employee t)->t.getSal()>10000;
		//Stream<Employee> s2=list.stream().filter((Predicate<Employee>)((Employee t)->t.getSal()>10000));
		Arrays.asList(new Employee(1,"ram",20000),new Employee(2,"shyam",4000),
		new Employee(3,"ganesh",15000)).stream()
		.filter((Employee t)->t.getSal()>10000)
		.forEach((e) -> System.out.println(e.getId()+" "+e.getName()+" "+e.getSal()));
		
	}
}