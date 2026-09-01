package arraylist;

public class CourseBean {
	private int courseid;
	private String coursename;
	private double coursefees;
	// parameterized constructor is acting like a setter method

	public CourseBean(int courseid, String coursename, double coursefees) {
		
		this.courseid = courseid;
		this.coursename = coursename;
		this.coursefees = coursefees;
	}

	@Override
	public String toString() {
		return "CourseBean [courseid=" + courseid + ", coursename=" + coursename + ", coursefees=" + coursefees + "]";
	}

}
