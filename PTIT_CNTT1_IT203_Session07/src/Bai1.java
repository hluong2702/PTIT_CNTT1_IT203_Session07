public class Bai1 {
    public static void main(String[] args) {
        System.out.println("=== DEMO: Instance vs Static Variables ===\n");

        Student student1 = new Student("B2101001", "Nguyễn Văn A");
        System.out.println("--- Sinh viên 1 ---");
        student1.displayStudentInfo();
        Student.displayTotalStudent();

        System.out.println();

        Student student2 = new Student("B2101002", "Trần Thị B");
        System.out.println("--- Sinh viên 2 ---");
        student2.displayStudentInfo();
        Student.displayTotalStudent();

        System.out.println();

        Student student3 = new Student("B2101003", "Lê Văn C");
        System.out.println("--- Sinh viên 3 ---");
        student3.displayStudentInfo();
        Student.displayTotalStudent();

        System.out.println();

        System.out.println("--- Kiểm tra lại sinh viên 1 ---");
        student1.displayStudentInfo();
        Student.displayTotalStudent();}
}
