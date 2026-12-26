package recordsIntro;

import java.util.logging.Level;
import java.util.logging.Logger;

public class MainRecord {
    private static final Logger logger = Logger.getLogger(MainRecord.class.getName());
    static void main() {
        Employee employee = new Employee(101, "NLTech");
        EmployeeRecord employeeRecord = new EmployeeRecord(101, "NLTech");

        logger.log(Level.INFO, employee.getName());
        logger.log(Level.SEVERE, employee.getName(), new RuntimeException("Test Exception"));
        //System.out.println(employeeRecord.id());
    }
}
