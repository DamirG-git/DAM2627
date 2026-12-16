package org.dg;

import org.dg.controller.DepartmentController;
import org.dg.controller.EmployeeController;
import org.dg.service.EmployeeService;
import org.dg.utils.ApplicationLogger;

import java.util.Scanner;
import java.util.zip.CheckedOutputStream;

public class CommandExecutor {

    private final ApplicationLogger logger;
    private final EmployeeController employeeController;
    private final DepartmentController departmentController;

    public static class Command {
        private Command() {
        }


        public static final String DEPARTMENTS_LONG = "--departments";
        public static final String DEPARTMENTS = "-d";


        public static final String EMPLOYEES_LONG = "--employees";
        public static final String EMPLOYEES = "-e";

        public static final String HELP_LONG = "--help";
        public static final String HELP = "-h";

        public static final String EXIT_LONG = "--exit";

        public static final String HELP_TEXT = """
                [Application options]
                    -h --help to show this message.
                    -d --departments to complete CRUD operations on departments.
                    -e --employees to complete CRUD operations on employees.
                
                    --exit to close application.
                """;
    }

    public CommandExecutor(ApplicationLogger logger, EmployeeController employeeController, DepartmentController departmentController) {
        this.logger = logger;
        this.employeeController = employeeController;
        this.departmentController = departmentController;
    }

    public CommandExecutor(ApplicationLogger logger) {
        this.logger = logger;
        this.employeeController = new EmployeeController(logger);
        this.departmentController = new DepartmentController(logger);
    }

    public static final String WARN_COMMAND_EMPTY = "The input command was empty!";
    public static final String WARN_INVALID_COMMAND = "Provided command is invalid: ";

    public void handleCommands() {
        logger.log(Command.HELP_TEXT, ApplicationLogger.LogLevel.INFO);
        var scanner = new Scanner(System.in);
        while (true) {
            var input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                logger.log(WARN_COMMAND_EMPTY, ApplicationLogger.LogLevel.WARNING);
                continue;
            }
            switch (input) {
                case Command.HELP, Command.HELP_LONG -> logger.log(Command.HELP_TEXT, ApplicationLogger.LogLevel.INFO);
                case Command.DEPARTMENTS, Command.DEPARTMENTS_LONG -> departmentController.controllerHandler(scanner);
                case Command.EMPLOYEES, Command.EMPLOYEES_LONG ->employeeController.controllerHandler(scanner);
                case Command.EXIT_LONG -> {
                    logger.log("Closing application...", ApplicationLogger.LogLevel.INFO);
                    System.exit(0);
                }
                default -> logger.log(WARN_INVALID_COMMAND + input, ApplicationLogger.LogLevel.WARNING);
            }

        }
    }


}
