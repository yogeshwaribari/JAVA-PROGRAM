import java.util.*;
class Qexception
{
public static void main (String x[])
{
	Scanner xyz=new Scanner(System.in);
	String str=null;
	try
	{
		System.out.println(str.length());
	}
	catch(NullPointerException e)
	{
	System.out.println(e);
	}
}
}