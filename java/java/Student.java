public class Student {
    
static  String clgName = "ABC";
        String proncipleName ="Bingo";
        int estYear =2011;

        int studentId;
        String name;
        long mobile;
        char gender;
        int yearOfDOB;
        int marks;
        double angOfMarks;

public static void main(String[] args) { 
    Student student1 = new Student();

    Student student2 = new Student();

    Student student3 = new Student();

    student1.studentId = 101;
    student1.name = "Jimmy";

    System.out.println(student1.studentId);
    System.out.println(student1.name);
    System.out.println(student2.name);

    clgName = "AEE";

    System.out.println(student1.clgName);
    System.out.println(student2.clgName);

}

}
