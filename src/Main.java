import java.util.*;
public class StudentGradeCalculator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the name of the Student: ");
		String name=sc.nextLine();
		System.out.print("Enter the marks of the Student: ");
		int marks=Integer.parseInt(sc.nextLine());
		Student s1=new Student(name,marks);
		StudentGrade gradeOfStudent=CalculateStudentGrade.calculateGrade(s1);
		System.out.println(gradeOfStudent);
		sc.close();
	}

}
class StudentGrade {
	private Student student;
	private char studentGrade;
	public StudentGrade(Student student, char studentGrade) {
		super();
		this.student = student;
		this.studentGrade = studentGrade;
	}
	public Student getStudent() {
		return student;
	}
	public void setStudent(Student student) {
		this.student = student;
	}
	public char getStudentGrade() {
		return studentGrade;
	}
	public void setStudentGrade(char studentGrade) {
		this.studentGrade = studentGrade;
	}
	@Override
	public String toString() {
		return "[The Student " + student + " has '" + studentGrade + "' Grade]";
	}
	
}

