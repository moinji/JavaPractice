import mylab.student.entity.Student;
import mylab.student.exception.InvalidGradeException;

public class ValidationTest {
    public static void main(String[] args) {
        System.out.println("=== 학년 검증 테스트 ===");
        
        // 정상 케이스 (1-4학년)
        for (int i = 1; i <= 4; i++) {
            try {
                Student student = new Student("2023000" + i, "학생" + i, "컴퓨터공학", i);
                System.out.println("✓ " + i + "학년: " + student);
            } catch (InvalidGradeException e) {
                System.out.println("✗ " + i + "학년: " + e.getMessage());
            }
        }
        
        // 비정상 케이스 (범위 외)
        int[] invalidGrades = {0, 5, -1, 10};
        for (int grade : invalidGrades) {
            try {
                Student student = new Student("2023999", "테스트학생", "컴퓨터공학", grade);
                System.out.println("✗ " + grade + "학년: 예외가 발생해야 함");
            } catch (InvalidGradeException e) {
                System.out.println("✓ " + grade + "학년: " + e.getMessage());
            }
        }
        
        // setter를 통한 검증
        System.out.println("\n=== setter를 통한 학년 변경 테스트 ===");
        try {
            Student student = new Student("20230001", "김민수", "컴퓨터공학", 2);
            System.out.println("초기값: " + student);
            
            student.setGrade(4);
            System.out.println("4학년으로 변경: " + student);
            
            student.setGrade(5);
            System.out.println("5학년으로 변경: 예외가 발생해야 함");
            
        } catch (InvalidGradeException e) {
            System.out.println("예외 발생: " + e.getMessage());
        }
    }
}