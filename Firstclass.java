

public class Firstclass {
	public int RollNumber;
	 private String Name;
	 protected String Department;
	 char section;
	 static String CollegeName="KIET";
	 public void   Student (int RollNo, String Name, String Department, char Section){
	        this.Name = Name;
	        this.Department = Department;
	        this.section = Section;
	        this.RollNumber = RollNo;
	    }
	 public void studying(int No_of_hours){
	  System.out.println("Student is studying for "+ No_of_hours);
	}
	

	public void playing(){
	  System.out.println("Student is playing");
	}
	public void  displayInfo(){
	  System.out.println("the name of the student is "+Name);
	  System.out.println("the college name is "+CollegeName);
	}
	public static void main(String[] args) {
	    Firstclass student1 = new Firstclass();
	    student1.Department="AI";
	    student1.Name="Mukesh";
	    student1.RollNumber= 2024;
	    student1.section='C';
	    Firstclass.CollegeName="IIT";
	    student1.displayInfo();
	    student1.playing();
	    student1.studying(5);
	 
	}
	}
    public void display
    

