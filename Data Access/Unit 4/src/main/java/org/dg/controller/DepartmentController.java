package org.dg.controller;

import org.dg.entities.Dept;
import org.dg.entities.Employee;
import org.dg.service.DepartmentService;
import org.dg.service.EmployeeService;
import org.dg.utils.ApplicationLogger;
import org.dg.utils.ApplicationValidator;

import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Function;

public class DepartmentController extends AbstractController {

    private final DepartmentService departmentService;
    private final EmployeeService employeeService;

    public DepartmentController(ApplicationLogger logger, DepartmentService departmentService, EmployeeService employeeService) {
        super(logger);
        this.departmentService = departmentService;
        this.employeeService = employeeService;
    }

    public DepartmentController(ApplicationLogger logger) {
        super(logger);
        this.employeeService = new EmployeeService(logger);
        this.departmentService = new DepartmentService(logger);

    }

    @Override
    public String getHelpText() {
        return """
                [Department commands]:
                  -h  --help to show help message.
                  -d, --delete <deptNo>  Delete a department by its id.
                  -a, --add              Add a new department.
                  -f, --find <deptNo>    Find a department by its id.
                  -u, --update <deptNo>  Update a department by its id.
                  -s, --show             Display all departments.
                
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
                case Commands.DELETE, Commands.DELETE_LONG -> deleteDepartment(scanner);
                case Commands.ADD, Commands.ADD_LONG -> addDepartment(scanner);
                case Commands.UPDATE, Commands.UPDATE_LONG -> updateDepartment(scanner);
                case Commands.SHOW, Commands.SHOW_LONG -> showDepartments();
                case Commands.FIND, Commands.FIND_LONG -> findDepartment(scanner);
                case Commands.EXIT_LONG -> System.exit(0);
                case Commands.RETURN_LONG -> {
                    return;
                }
                default -> logger.log(WARN_INVALID_COMMAND + input, ApplicationLogger.LogLevel.WARNING);

            }
        }
    }

    public static final String INFO_DELETE_INSTRUCTION = "Provide a valid ID of a department to delete.";
    public static final String INFO_DELETION_CANCELLED = "Deletion was cancelled.\n";

    public static final String WARN_INVALID_DEPT_ID = "The input id is invalid:";

    public static final String WARN_DEPT_NOT_FOUND = "The department with the specified id does not exist: ";


    //Delete done.
    private void deleteDepartment(Scanner scanner) {

        logger.log(Commands.RETURN_HELP + INFO_DELETE_INSTRUCTION,
                ApplicationLogger.LogLevel.INFO);
        Dept department = new Dept();
        Dept dbDepartment;

        while (true) {
            if (validateAndSetField("Department ID:", scanner, Dept::validateId,
                    department::setId)) return;
            dbDepartment = departmentService.findById(department.getId());
            if (dbDepartment != null) break;
            logger.log(WARN_DEPT_NOT_FOUND + department.getId(),
                    ApplicationLogger.LogLevel.WARNING);
        }

        logger.log(formatDeleteDepartment(dbDepartment),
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
                    departmentService.delete(dbDepartment.getId());
                    logger.log(INFO_SUCCESS + INFO_RETURN_CALL,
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

    public static final String INFO_ADD_HELP = "Provide necessary inputs to add a department.\n";
    public static final String INFO_ADDED_DEPARTMENT_FORMAT_ID_NAME_LOC = "\nSuccessfully added department %d (%s) in %s.";

    public static final String WARN_DEPARTMENT_ALREADY_EXISTS = "Department with provided ID already exists: ";

    public static final String ERROR_ERROR_ON_ADDING_DEPT = "Exception on adding a department: ";

    private void addDepartment(Scanner scanner) {
        logger.log(Commands.RETURN_HELP + INFO_ADD_HELP, ApplicationLogger.LogLevel.INFO);

        Dept department = new Dept();

        if (validateAndSetField("Department ID:", scanner, Dept::validateId,
                department::setId)) return;

        if (validateAndSetField("Department name:", scanner, Dept::validateName,
                department::setDname)) return;

        if (validateAndSetField("Department loc:", scanner, Dept::validateLoc,
                department::setLoc)) return;
        try {

            var exists = departmentService.findById(department.getId());
            if (exists != null) {
                logger.log(WARN_DEPARTMENT_ALREADY_EXISTS + department.getId(), ApplicationLogger.LogLevel.WARNING);
                if (validateAndSetField("Department ID:", scanner, Dept::validateId,
                        department::setId)) return;
            }

            departmentService.addDepartment(department);
            logger.log(
                    String.format(
                            INFO_ADDED_DEPARTMENT_FORMAT_ID_NAME_LOC,
                            department.getId(),
                            department.getDname(),
                            department.getLoc()),
                    ApplicationLogger.LogLevel.INFO);
            logger.log(INFO_RETURN_CALL,
                    ApplicationLogger.LogLevel.INFO);
        } catch (Exception e) {
            logger.log(ERROR_ERROR_ON_ADDING_DEPT,
                    ApplicationLogger.LogLevel.ERROR);
            logger.log(INFO_RETURN_CALL,
                    ApplicationLogger.LogLevel.INFO);
        }


    }

    private static final String INFO_UPDATE_HELP = "Provide and ID and values you wish to change.\n";

    private static final String WARN_DEPARTMENT_DOES_NOT_EXIST = "The department does not exist: ";

    private void updateDepartment(Scanner scanner) {
        logger.log(Commands.RETURN_HELP + INFO_UPDATE_HELP, ApplicationLogger.LogLevel.INFO);
        Dept department = getDepartment(scanner);
        if (department == null) return;

        if (validateAndSetField("(" + department.getDname() + ") old department name, new name:", scanner, Dept::validateName,
                department::setDname)) return;

        if (validateAndSetField("(" + department.getLoc() + ") old department loc, new loc:", scanner, Dept::validateLoc,
                department::setLoc)) return;

        var result = departmentService.updateDepartment(department);

        logger.log(String.format("Department updated, new department (%d) is called (%s) and located in (%s)", result.getId(), result.getDname(), result.getLoc()), ApplicationLogger.LogLevel.INFO);
        logger.log(INFO_RETURN_CALL,
                ApplicationLogger.LogLevel.INFO);


    }

    public static final String INFO_FIND_HELP = "Provide department id to search:";
    public static final String INFO_FOUND_DEPT = "Department found!\n";
    public static final String WARN_NO_EMPLOYEES = "No employees found belonging to the department!\n";


    private void findDepartment(Scanner scanner) {
        Dept department = getDepartment(scanner);
        if (department == null) return;
        var employees = employeeService.findAllByDeptId(department.getId());
        logger.log(INFO_FOUND_DEPT + formatInfoDepartmentMessage(department, employees), ApplicationLogger.LogLevel.INFO);
        logger.log(INFO_RETURN_CALL,
                ApplicationLogger.LogLevel.INFO);
    }

    private Dept getDepartment(Scanner scanner) {
        logger.log(Commands.RETURN_HELP + INFO_FIND_HELP, ApplicationLogger.LogLevel.INFO);
        Dept department = new Dept();
        Dept dbDepartment;
        while (true) {
            if (validateAndSetField("Department ID:", scanner, Dept::validateId,
                    department::setId)) return null;
            dbDepartment = departmentService.findById(department.getId());
            if (dbDepartment != null)
                break;

            logger.log(WARN_DEPARTMENT_DOES_NOT_EXIST + department.getId(), ApplicationLogger.LogLevel.WARNING);
        }
        return dbDepartment;
    }

    public static final String INFO_SHOW_DEPT = "Listing all departments!\n";

    public static final String WARN_NO_DEPARTMENTS_FOUND = "No departments found in the DB!";

    private void showDepartments() {
        var departments = departmentService.findAll();
        if (departments.isEmpty()) {
            logger.log(WARN_NO_DEPARTMENTS_FOUND, ApplicationLogger.LogLevel.WARNING);
            return;
        }
        var builder = new StringBuilder();
        builder.append(INFO_SHOW_DEPT);
        for (var department : departments) {
            builder.append("    - (").append(department.getId()).append(") ").append(department.getDname()).append(" located in ").append(department.getLoc() == null ? "no loc" : department.getLoc()).append("\n");
        }
        logger.log(builder.toString(), ApplicationLogger.LogLevel.INFO);
    }

    private String formatInfoDepartmentMessage(Dept department, List<Employee> employees) {
        var builder = new StringBuilder();
        builder.append(department.getDname()).append(" in ").append(department.getLoc()).append("\n");
        if (employees.isEmpty()) {
            builder.append(WARN_NO_EMPLOYEES);
            return builder.toString();
        }
        builder.append("Workers in this department.\n");
        for (Employee employee : employees) {
            builder.append(employee.getEname()).append(", ");
        }
        return builder.toString();
    }

    private String formatDeleteDepartment(Dept dept) {
        return "Are you sure you want to delete this department: \n" +
                dept.getId() + " named " + dept.getDname() + " located in:" + dept.getLoc() + "\n   --yes / --no";
    }

}
