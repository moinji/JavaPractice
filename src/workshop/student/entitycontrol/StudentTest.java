package workshop.student.entitycontrol;

import workshop.student.entity.Student;
import workshop.student.exception.InvalidGradeException;

public class StudentTest {
    public static void main(String[] args) {
        Student student = new Student();
        student.setStudentId("2025001");
        student.setName("김민수");
        student.setMajor("컴퓨터공학");
        student.setGrade(3);

        student.printInfo();  // 김민수 / 컴퓨터공학 / 3학년

        System.out.println("5학년으로 변경");

        try {
            student.setGrade(5);  // 예외 발생
        } catch (InvalidGradeException e) {
            System.out.println(e.getMessage());  // 학년은 1~4 사이여야 합니다.
        }
    }
}
