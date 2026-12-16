package org.dg.controller;

import org.dg.entities.Dept;
import org.dg.entities.Employee;
import org.dg.service.DepartmentService;
import org.dg.service.EmployeeService;
import org.dg.utils.ApplicationLogger;
import org.dg.utils.ApplicationValidator;

import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Function;

public class EmployeeController extends AbstractController {

    private final EmployeeService employeeService;
    private final DepartmentService departmentService;

    public EmployeeController(ApplicationLogger logger, EmployeeService employeeService, DepartmentService departmentService) {
        super(logger);
        this.employeeService = employeeService;
        this.departmentService = departmentService;
    }

    public EmployeeController(ApplicationLogger logger) {
        super(logger);
        this.employeeService = new EmployeeService(logger);
        this.departmentService = new DepartmentService(logger);
    }

    @Override
    public String getHelpText() {
        return """
                [Department commands]:
                  -h  --help to show help message.
                  -d, --delete <deptNo>  Delete an employee by its id.
                  -a, --add              Add a new employee.
                  -f, --find <deptNo>    Find a employee by its id.
                  -u, --update <deptNo>  Update a employee by its id.
                  -s, --show             Display all employees.
                
                  --return               To return back to main menu.
                  --exit                 To fully exit the application.
                """;

    }

    public static final String WARN_INVALID_COMMAND = "The provided command is invalid: ";
    public static final String WARN_EMPTY_COMMAND = "Command input was empty!";

    public void controllerHandler(Scanner scanner) {
        logger.log(getHelpText(), ApplicationLogger.LogLevel.INFO);
        while (true) {
            var input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                logger.log(WARN_EMPTY_COMMAND, ApplicationLogger.LogLevel.WARNING);
                logger.log(Commands.HELP_TEXT_SHORT, ApplicationLogger.LogLevel.INFO);
                continue;
            }
            switch (input.toLowerCase()) {
                case Commands.HELP, Commands.HELP_LONG ->
                        logger.log(getHelpText(), ApplicationLogger.LogLevel.INFO);
                case Commands.DELETE, Commands.DELETE_LONG ->
                        deleteEmployee(scanner);
                case Commands.ADD, Commands.ADD_LONG -> addEmployee(scanner);
                case Commands.UPDATE, Commands.UPDATE_LONG ->
                        updateEmployee(scanner);
                case Commands.SHOW, Commands.SHOW_LONG -> showEmployees();
                case Commands.FIND, Commands.FIND_LONG ->
                        findEmployee(scanner);
                case Commands.EXIT_LONG -> System.exit(0);
                case Commands.RETURN_LONG -> {
                    return;
                }
                default -> logger.log(WARN_INVALID_COMMAND + input, ApplicationLogger.LogLevel.WARNING);

            }
        }
    }

    public static final String INFO_DELETE_INSTRUCTION = "Provide a valid ID of an employee to delete.";
    public static final String INFO_DELETION_CANCELLED = "Deletion was cancelled.\n";

    public static final String WARN_INVALID_DEPT_ID = "The input id is invalid:";

    public static final String WARN_EMPLOYEE_NOT_FOUND = "The employee with the specified id does not exist: ";


    private void deleteEmployee(Scanner scanner) {

        logger.log(Commands.RETURN_HELP + INFO_DELETE_INSTRUCTION,
                ApplicationLogger.LogLevel.INFO);
        Employee employee = new Employee();
        Employee dbEmployee;

        while (true) {
            if (validateAndSetFieldSkippable("Employee ID:", scanner, Dept::validateId,
                    employee::setId)) return;
            dbEmployee = employeeService.findById(employee.getId());
            if (dbEmployee != null) break;
            logger.log(WARN_EMPLOYEE_NOT_FOUND + employee.getId(),
                    ApplicationLogger.LogLevel.WARNING);
        }

        logger.log(formatDeleteEmployee(dbEmployee),
                ApplicationLogger.LogLevel.INFO);

        while (true) {
            var input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                logger.log(WARN_EMPTY_COMMAND,
                        ApplicationLogger.LogLevel.WARNING);
                continue;
            }
            switch (input.toLowerCase()) {
                case Commands.YES_LONG -> {
                    employeeService.delete(dbEmployee.getId());
                    logger.log(INFO_SUCCESS +INFO_RETURN_CALL,
                            ApplicationLogger.LogLevel.INFO);
                    return;
                }
                case Commands.NO_LONG -> {
                    logger.log(INFO_DELETION_CANCELLED + INFO_RETURN_CALL,
                            ApplicationLogger.LogLevel.INFO);
                    return;
                }
                default -> logger.log(WARN_INVALID_COMMAND,
                        ApplicationLogger.LogLevel.WARNING);

            }
        }


    }


    public static final String INFO_ADD_HELP = "Provide necessary inputs to add an employee.\n";
    public static final String INFO_ADDED_EMPLOYEE_FORMAT_ID_NAME_DEPT_POS = "\nSuccessfully added employee (%d) %s works in %s department, at %s. position.";

    public static final String WARN_EMPLOYEE_ALREADY_EXISTS = "Employee with provided ID already exists: ";
    public static final String WARN_DEPARTMENT_NOT_FOUND = "Department with provided ID does not exist: ";

    public static final String ERROR_ERROR_ON_ADDING_EMPLOYEE = "Exception on adding an employee: ";

    private void addEmployee(Scanner scanner) {
        logger.log(Commands.RETURN_HELP + Commands.SKIP_HELP + INFO_ADD_HELP, ApplicationLogger.LogLevel.INFO);

        Employee employee = new Employee();
        Dept dept = new Dept();

        if (validateAndSetField("Employee ID:", scanner, Employee::validateId,
                employee::setId)) return;

        if (validateAndSetField("Employee name:", scanner, Employee::validateName,
                employee::setEname)) return;

        if (validateAndSetFieldSkippable("Employee job:", scanner, Employee::validateJob,
                employee::setJob)) return;
        try {

            var exists = employeeService.findById(employee.getId());
            if (exists != null) {
                logger.log(WARN_EMPLOYEE_ALREADY_EXISTS + employee.getId(), ApplicationLogger.LogLevel.WARNING);
                if (validateAndSetFieldSkippable("Employee ID:", scanner, Employee::validateId,
                        employee::setId)) return;
            }

            while (true) {
                if (validateAndSetFieldSkippable("Department id:", scanner, Dept::validateId,
                        dept::setId)) return;
                var result = departmentService.findById(dept.getId());
                if (result != null) {
                    dept = result;
                    break;
                }
                logger.log(WARN_DEPARTMENT_NOT_FOUND + employee.getId(), ApplicationLogger.LogLevel.WARNING);
            }
            employee.setDeptno(dept);

            employeeService.addEmployee(employee);
            logger.log(
                    String.format(
                            INFO_ADDED_EMPLOYEE_FORMAT_ID_NAME_DEPT_POS,
                            employee.getId(),
                            employee.getEname(),
                            employee.getDeptno().getDname(),
                            employee.getJob()),
                    ApplicationLogger.LogLevel.INFO);
            logger.log(INFO_RETURN_CALL,
                    ApplicationLogger.LogLevel.INFO);
        } catch (Exception e) {
            logger.log(ERROR_ERROR_ON_ADDING_EMPLOYEE,
                    ApplicationLogger.LogLevel.ERROR);
            logger.log(INFO_RETURN_CALL,
                    ApplicationLogger.LogLevel.INFO);
        }


    }


    private static final String INFO_UPDATE_HELP = "Provide and ID and values you wish to change.\n";
    public static final String INFO_UPDATED_DEPARTMENT = "New department set: ";
    public static final String INFO_UPDATED_EMPLOYEE = "Employee updated!\n";

    private static final String WARN_EMPLOYEE_DOES_NOT_EXIST = "The employee does not exist: ";

    private void updateEmployee(Scanner scanner) {
        logger.log(Commands.RETURN_HELP + Commands.SKIP_HELP + INFO_UPDATE_HELP, ApplicationLogger.LogLevel.INFO);
        Employee employee = getEmployee(scanner);
        Dept dept = new Dept();
        if (employee == null) return;

        if (validateAndSetFieldSkippable("(" + employee.getEname() + ") old employee name, new name:", scanner, Employee::validateName,
                employee::setEname)) return;

        if (validateAndSetFieldSkippable("(" + employee.getJob() + ") old employee job, new job:", scanner, Employee::validateJob,
                employee::setJob)) return;
        while (true) {
            if (validateAndSetFieldSkippable("(" + employee.getDeptno().getId() + ")" + employee.getDeptno().getDname() + " old employee department, new department id:", scanner, Dept::validateId,
                    dept::setId)) return;
            if (dept.getId() == null) break; // Value skipped.
            var result = departmentService.findById(dept.getId());
            if (result == null) {
                logger.log(WARN_DEPARTMENT_NOT_FOUND + dept.getId(), ApplicationLogger.LogLevel.WARNING);
            } else {
                employee.setDeptno(result);
                logger.log(INFO_UPDATED_DEPARTMENT + result.getDname(), ApplicationLogger.LogLevel.INFO);
                break;
            }

        }


        var result = employeeService.updateEmployee(employee);

        logger.log(INFO_UPDATED_EMPLOYEE+formatEmployeeMessage(result),
                ApplicationLogger.LogLevel.INFO);
        logger.log(INFO_RETURN_CALL,
                ApplicationLogger.LogLevel.INFO);


    }

    public static final String INFO_FIND_HELP = "Provide employee id to search:";
    public static final String INFO_FOUND_EMPLOYEE = "Employee found!\n";


    private void findEmployee(Scanner scanner) {
        Employee employee = getEmployee(scanner);
        if (employee == null) return;
        logger.log(INFO_FOUND_EMPLOYEE + formatEmployeeMessage(employee), ApplicationLogger.LogLevel.INFO);
        logger.log(INFO_RETURN_CALL,
                ApplicationLogger.LogLevel.INFO);
    }

    private Employee getEmployee(Scanner scanner) {
        logger.log(Commands.RETURN_HELP + INFO_FIND_HELP, ApplicationLogger.LogLevel.INFO);
        Employee emp = new Employee();
        Employee dbEmployee;
        while (true) {
            if (validateAndSetField("Employee ID:", scanner, Employee::validateId,
                    emp::setId)) return null;
            dbEmployee = employeeService.findById(emp.getId());
            if (dbEmployee != null)
                break;

            logger.log(WARN_EMPLOYEE_DOES_NOT_EXIST + emp.getId(), ApplicationLogger.LogLevel.WARNING);
        }
        return dbEmployee;
    }

    public static final String INFO_SHOW_EMPLOYEES = "Listing all employees!\n";

    public static final String WARN_NO_EMPLOYEES_FOUND = "No employees found in the DB!";

    private void showEmployees() {
        var employees = employeeService.findAll();
        if (employees.isEmpty()) {
            logger.log(WARN_NO_EMPLOYEES_FOUND, ApplicationLogger.LogLevel.WARNING);
            return;
        }
        var builder = new StringBuilder();
        builder.append(INFO_SHOW_EMPLOYEES);
        for (var employee : employees) {
            builder.append("    - (").append(employee.getId()).append(") ").append(employee.getEname()).append(employee.getJob() == null ? " with no job " : "with job "+employee.getJob()).append("\n");
        }
        logger.log(builder.toString(), ApplicationLogger.LogLevel.INFO);
    }

    private String formatEmployeeMessage(Employee emp) {
        //name:%s job:%s works in department (%d) %s."
        return  "name: " +
                emp.getEname() +
                " job: " +
                emp.getJob() +
                " works in department (" +
                emp.getDeptno()
                        .getId() +
                ") " +
                emp.getDeptno().getDname() +
                "\n";
    }

    private String formatDeleteEmployee(Employee emp) {
        return "Are you sure you want to delete this employee: \n" +
                "(" + emp.getId() + ")  " + emp.getEname() + " | " + emp.getJob() + "\n   --yes / --no";
    }


}
