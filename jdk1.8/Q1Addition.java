/*Create a Functional Interface called Addition with one method add(int a, int b). 
Implement it using Lambda and print the addition of 10 and 20.*/

interface Addition
{
	int add(int a,int b);
}

class Q1Addition
{
	public static void main(String x[])
	{
		Addition ad=(a,b)-> a+b;
		System.out.println(ad.add(10,20));
	}
}