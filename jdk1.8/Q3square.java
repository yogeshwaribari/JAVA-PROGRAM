/*Create a Functional Interface called Square with method getSquare(int no). 
Calculate the square of 7 using Lambda.*/

interface square
{
	int getSquare(int no);
}
class Q3square
{
	public static void main(String x[])
	{
		square s=(no) -> no*no;
		System.out.println(s.getSquare(7));
	}
}