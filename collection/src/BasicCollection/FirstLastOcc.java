/*Q5. Find First and Last Occurrence
Problem Statement: Given an ArrayList containing duplicate values, find the first and last occurrence of a specified element.
Input:
10 20 30 20 40 20 50
Search: 20
Output:
First Index: 1
Last Index: 5
*/
package BasicCollection;

import java.util.*;
public class FirstLastOcc {

	public static void main(String[] args) {
		Scanner xyz=new Scanner(System.in);
		ArrayList<Integer> al=new ArrayList<Integer>();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(20);
		al.add(40);
		al.add(20);
		al.add(50);
		
		System.out.println("Enter Search key");
		int skey=xyz.nextInt();
		
		System.out.println("First Index :"+al.indexOf(skey));
		System.out.println("Last Index :"+al.lastIndexOf(skey));

	}

}
