package student;

public class OnlineStudent extends class2{
	int int_speed;
	String Platform;


	public OnlineStudent(int RollNumber, String Name, String Department, char section,int int_speed , String Platform) {
		  super(RollNumber, Name, Department, section);
		  this.int_speed = int_speed;
		  this.Platform = Platform;
	}
}
