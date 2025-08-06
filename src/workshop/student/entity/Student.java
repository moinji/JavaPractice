package workshop.student.entity;

import workshop.student.entitycontrol.StudentTest;
import workshop.student.exception.InvalidGradeException;

public class Student {
    private String studentId;
    private String name;
    private String major;
    private int grade;

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        if (grade >= 1 && grade <= 4) {
            this.grade = grade;
        } else {
            // 예외 발생
            throw new InvalidGradeException("학년은 1~4 사이여야 합니다.");
        }
    }

    public void printInfo() {
        System.out.printf("%s / %s / %d학년\n", name, major, grade);
    }
}
