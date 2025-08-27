package student;

// Parent class
public class class2 {
    public int RollNumber;
    private String Name;
    protected String Department;
    char section;
    static String collegename = "KIET"; // class variable

    // Parameterized constructor
    public class2(int RollNumber, String Name, String Department, char section) {
        this.RollNumber = RollNumber;
        this.Name = Name;
        this.Department = Department;
        this.section = section;
    }

    // Default constructor
    public class2() {
        this.RollNumber = 3;
        this.Name = "Unknown";
        this.Department = "AI";
        this.section = 'C';
    }

    // Copy constructor
    public class2(class2 obj) {
        this.RollNumber = obj.RollNumber;
        this.Name = obj.Name;
        this.Department = obj.Department;
        this.section = obj.section;
    }

    public void studying(int No_of_hours) {
        System.out.println("The student is studying for " + No_of_hours + " hours");
    }

    public void playing() {
        System.out.println("Student is playing");
    }

    // ✅ New method so RegularStudent can override
    public void payfees() {
        System.out.println("The student has submitted the tuition fee");
    }

    public void displayInfo() {
        System.out.println("Name: " + Name + " | College: " + collegename);
        System.out.println("Department: " + Department + " | Section: " + section);
    }

    public static void main(String args[]) {
        class2 student1 = new class2(1, "Samveg", "AI", 'C'); // parameterized constructor
        class2 student2 = new class2(); // default constructor

        student1.displayInfo();
        student2.displayInfo();

        // Changing static variable
        class2.collegename = "NIT";
//        student1.displayInfo();
//        student2.displayInfo();
//
//        // Updating values
//        student1.Department = "AI";
//        student1.Name = "Samveg";
//        student1.RollNumber = 67;
//        student1.section = 'C';
//        student1.playing();
//       //// student1.studying(5);

        // ✅ Testing RegularStudent
        RegularStudent rs = new RegularStudent(10, "Rahul", "CSE", 'A', 85, "Room-123");
//        rs.displayInfo();
       // rs.submitAssignment(); 3
        rs.payfees(); // overridden method
    }
}
