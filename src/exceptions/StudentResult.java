package exceptions;

public class StudentResult {

    String studentId;
    String studentName;
    int marks1;
    int marks2;
    int marks3;
    int total;
    double percentage;

    public StudentResult(String studentId, String studentName, int marks1, int marks2, int marks3) {
        this.studentName = studentName;
        this.studentId = studentId;
        this.marks1 = marks1;
        this.marks2 = marks2;
        this.marks3 = marks3;
    }

    public void validateMarks() throws InvalidMarksException {
        if (
            marks1 < 0 || marks2 < 0 || marks3 < 0 || marks1 > 100 || marks2 > 100 || marks3 > 100
        ) {
            throw new InvalidMarksException("error :marks shoould be in 0-100");
        }
    }

    public void calculateTotal() {
        total = marks1 + marks2 + marks3;
        System.out.println("total :" + total);
    }

    public void calculatePercentage() {
        percentage = (total / 300.0) * 100;
        System.out.println("percentage:" + percentage);
    }

    public void checkResult() throws FailException {
        if (marks1 < 35 || marks2 < 35 || marks3 < 35) {
            throw new FailException("error:student failed in one or more subject");
        }
        System.out.println("result :pass ");
    }

    public void display() {
        System.out.println(
            "name:" +
                studentName +
                "\n id:" +
                studentId +
                "\n marks:" +
                marks1 +
                "," +
                marks2 +
                "," +
                marks3
        );
    }

    public static void main(String[] args) {
        StudentResult s1 = new StudentResult("101", "bharath", 760, 86, 98);
        StudentResult s3 = new StudentResult("102", "rajesh", 21, 54, 65);
        StudentResult s2 = new StudentResult("103", "kumar", 23, 76, 88);
        StudentResult students[] = { s1, s2, s3 };

        for (int i = 0; i < students.length; i++) {
            try {
                students[i].display();
                students[i].validateMarks();
                students[i].calculateTotal();
                students[i].calculatePercentage();
                students[i].checkResult();
            } catch (InvalidMarksException e) {
                System.out.println(e.getMessage());
            } catch (FailException e) {
                System.out.println(e.getMessage());
            }
            System.out.println();
        }
    }
}
