package exceptions;

/*StudentResult Attendance Validation
Scenario:
A student must have at least 75% attendance to write the final exam. If attendance is below 75%, throw a custom exception
*/
public class AttendanceValidation {

    public static void Check(int per) throws LowAttendanceException {
        if (per < 75) {
            new LowAttendanceException("attende less thsn 75");
        }
        System.out.println(" ypur attends is above 75");
    }

    public static void main(String[] args) {
        try {
            Check(56);
        } catch (LowAttendanceException e) {
            System.out.println(e.getMessage());
        }
    }
}
