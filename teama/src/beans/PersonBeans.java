package beans;

public class PersonBeans {
	/*
	 Bean with other bean
	 Aggregation relationship
	 Indirect relationship
	 HAS -A- Relationship
	 wrapper class
	 */

	 private int pid;
	 private String pname;
	 public int getPid() {
		 return pid;
	 }
	 public void setPid(int pid) {
		 this.pid = pid;
	 }
	 public String getPname() {
		 return pname;
	 }
	 public void setPname(String pname) {
		 this.pname = pname;
	 }
	 @Override
	 public String toString() {
		return "PersonBeans [pid=" + pid + ", pname=" + pname + "]";
	 }
	 
}
