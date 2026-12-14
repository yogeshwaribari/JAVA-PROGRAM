/*Q64. create abstract class Parking
Abstract method calculateFee().
Subclasses:

CarParking

BikeParking

Input
Hours :-5
Rate :-20
output 
Fee:-100*/
import java.util.*;
abstract class Parking{
	int hour;
	int rate;
	Parking(int hour,int rate)
	{
		this.hour=hour;
		this.rate=rate;
	}
	abstract void calculateFee();
}
class CarParking extends Parking
{
	CarParking(int hour,int rate)
	{
		super(hour,rate);
	}
	void calculateFee()
	{
		System.out.println("Fees :"+(hour*rate));
	}
}
class BikeParking extends Parking
{
	
	BikeParking(int hour,int rate)
	{
		super(hour,rate);
	}
	void calculateFee()
	{
		System.out.println("Fees :"+(hour*rate));
	}
}
class Q64Parking
{
	public static void main(String x[])
	{
		Scanner xyz=new Scanner(System.in);
		System.out.println("1.CarParking\n2.BikeParking");
		System.out.println("Enter your choice");
		int n=xyz.nextInt();
		System.out.println("Enter Hours");
		int hr=xyz.nextInt();
		System.out.println("Enter Rate");
		int rate=xyz.nextInt();
		Parking p;
		switch(n)
		{
			case 1:
			p=new CarParking(hr,rate);
			p.calculateFee();
			break;
			
			
			case 2:
			p=new BikeParking(hr,rate);
			p.calculateFee();
			break;
			
			default:
			System.out.println("Wrong choice");
		}
	}
}