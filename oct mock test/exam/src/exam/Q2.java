/*Q2. Write a program to any languages find and display all contiguous subarrays whose sum 
		equals a given target value. The array may contain positive, negative, and zero values. 
		 Input: arr = [1, 2, 3, -2, 5, -3, 2]  target = 5  Output:  [2, 3]  [2, 3, -2, 5, -3]  
		 [3, -2, 5, -3, 2]  [5] */
		
package exam;
import java.util.*;
public class Q2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
				 Scanner xyz=new Scanner(System.in);
				 System.out.println("Enter size");
				 int n=xyz.nextInt();
				 int a[]=new int[n];
				 System.out.println("Enter elements");
				 for(int i=0;i<n;i++)
				 {
					 a[i]=xyz.nextInt();
				 }
				 int target=5;
				 System.out.println("Sub Arrays");
				 for(int i=0;i<n;i++)
				 {
					 int sum=0;
					 for(int j=i;j<n;j++)
					 {
						 sum=sum+a[j];
						 if(sum==target)
						 {
							 for(int k=i;k<=j;k++)
							 {
								 System.out.print(a[k]);
								 if(k<j)
								 {
								 System.out.print(",");
								 }
							 }
							 System.out.println();
						 }
					 }
				 }
		 }
}
