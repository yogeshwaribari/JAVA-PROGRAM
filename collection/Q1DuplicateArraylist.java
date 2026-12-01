/*1. Remove Duplicates from an ArrayList
Difficulty: Easy
Problem Statement
Given an ArrayList<Integer> containing duplicate elements, remove all duplicate 
values while preserving the order of their first occurrence.
Example
Input:
[10, 20, 10, 30, 20, 40]
*/
import java.util.*;
class Q1DuplicateArraylist
{
	public static void main(String x[])
	{
		ArrayList <Integer> al=new ArrayList<>();
		al.add(10);
		al.add(20);
		al.add(10);
		al.add(30);
		al.add(20);
		al.add(40);
		
		ArrayList <Integer> l=new ArrayList<>();
		for(Integer val:al)
		{
			if(!l.contains(val))
			{
				l.add(val);
				
			}
		}
		System.out.println(l);
		
	}
}