package beans;

public class ProfBean {
private int profid;
private String profname;
private PersonBeans pb;
public int getProfid() {
	return profid;
}
public void setProfid(int profid) {
	this.profid = profid;
}
public String getProfname() {
	return profname;
}
public void setProfname(String profname) {
	this.profname = profname;
}
public PersonBeans getPb() {
	return pb;
}
public void setPb(PersonBeans pb) {
	this.pb = pb;
}


}

