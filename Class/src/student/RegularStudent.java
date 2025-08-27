package student;

public class RegularStudent extends class2 {
    int attend_per;
    String class_room;

    public RegularStudent(int RollNumber, String Name, String Department, char section, int attend_per, String class_room) {
        super(RollNumber, Name, Department, section); // call parent constructor
        this.attend_per = attend_per;
        this.class_room = class_room;
    }

    public void submitAssignment() {
        System.out.println("The Student has submitted the assignment");
    }

    // ✅ Overriding parent method
    @Override
    public void payfees() {
        super.payfees(); // calls parent version first[67
        System.out.println("The student in classroom " + class_room + 
                           " has submitted the tuition fee + lab fee + library fee");
    }
    
   
}
