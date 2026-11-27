/*Create a Functional Interface called Message with method show(). 
Print your name using Lambda.*/

interface Message
{
	void show();
}
class Q2Messageprint
{
	public static void main(String x[])
	{
		Message m=()-> System.out.println("Yogeshwari");
		m.show();
	}
}