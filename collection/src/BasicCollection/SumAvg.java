/*Q7. Calculate Sum and Average
Problem Statement: Given an ArrayList of integers, calculate the sum and average of all elements.
Input:
10 20 30 40 50
Output:
Sum: 150
Average: 30
*/
package BasicCollection;

import java.util.ArrayList;

public class SumAvg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList< Integer> al=new ArrayList<Integer>();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		
		int sum=0;
		for(Integer val:al)
		{
			sum=sum+val;
		}
		int avg=sum/al.size();
		System.out.println("Sum :"+sum);
		System.out.println("Avg :"+avg);

	}

}
