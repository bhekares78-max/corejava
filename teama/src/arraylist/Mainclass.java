package arraylist;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Mainclass {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter Course ID , Course Name , Course Fess");
		CourseBean cb =new CourseBean(sc.nextInt(),sc.next(),sc.nextDouble());
		
		ArrayList<CourseBean> a=new ArrayList<CourseBean>();
		System.out.println("Enter Course ID , Course Name , Course Fess");
		
		
		a.add(new CourseBean (sc.nextInt(),sc.next(),sc.nextDouble()));
		System.out.println("Enter Course ID , Course Name , Course Fess");
		a.add(new CourseBean (sc.nextInt(),sc.next(),sc.nextDouble()));
		a.add(cb);
		Iterator<CourseBean> iter=a.iterator();
		while(iter.hasNext())
		{
			System.out.println(iter.next());
			
		}
			
		
		
		
		
	/*	// TODO Auto-generated method stub
CourseBean cb=new CourseBean(101,"Java",45565);
// this data is used for storing in private variables

  ArrayList<CourseBean> a=new ArrayList<CourseBean>();
  //ArrayList is predefined class from java.util package
  
  // following data will be stored in Arraylist
  a.add(new CourseBean(102,"Software Testing",64737));
  a.add(new CourseBean(103,"Python",65894));
  a.add(cb);
  
  Iterator<CourseBean> iter=a.iterator();
  // iterator is predefined interface from java.util package
  
  // hasnext() is predefined method of iterator
   
	while(iter.hasNext())
	{
		System.out.println(iter.next());
		*/
	}
		}



