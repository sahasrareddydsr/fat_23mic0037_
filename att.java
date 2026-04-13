import java.time.LocalDate;

public class Attendancee{
	public static void main(String[] args) {
		String studentName="Sahasra";
		String registrationNumber="23MIC0037";
		String courseName="Application Development and Deployment Architecture";
		String department="CSE";
		int classesConducted=50;
		int classesAttended=42;
		double attendancePercentage=((double)classesAttended/classesConducted)*100;
		String attendanceStatus;
		if(attendancePercentage >=75) {
			attendanceStatus="Eligible";
		}else {
			attendanceStatus="Not Eligible";
		}
		LocalDate date=LocalDate.now();
		System.out.println("ATTENDANCE DETAILS:");
		System.out.println("Student Name:"+studentName);
		System.out.println("Registration Number:"+ registrationNumber);
		System.out.println("Course Name:"+ courseName);
		System.out.println("Department:"+ department);
		System.out.println("classes Conducted: "+ classesConducted);
		System.out.println("classes Attended:"+ classesAttended);
		System.out.println("Attendance Percentage:"+ attendancePercentage+"%");
		
        System.out.println("Attendance Status: " + status);
        System.out.println("Date: " + date);
        System.out.println("Message: Attendance Build Successful");
    }
}
