package org.dg.controller;

import org.dg.utils.ApplicationLogger;
import org.dg.utils.ApplicationValidator;

import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Function;

public abstract class AbstractController {
    protected final ApplicationLogger logger;

    protected AbstractController(ApplicationLogger logger) {
        this.logger = logger;
    }

    protected static class Commands {
        // Delete
        public static final String DELETE = "-d";
        public static final String DELETE_LONG = "--delete";

        // Add
        public static final String ADD = "-a";
        public static final String ADD_LONG = "--add";

        // Find
        public static final String FIND = "-f";
        public static final String FIND_LONG = "--find";

        // Update
        public static final String UPDATE = "-u";
        public static final String UPDATE_LONG = "--update";

        // Show
        public static final String SHOW = "-s";
        public static final String SHOW_LONG = "--show";

        // Exit
        public static final String EXIT_LONG = "--exit";

        // Return
        public static final String RETURN_LONG = "--return";
        public static final String RETURN_HELP = "  --return to return to main menu.\n";

        // Confirmations
        public static final String YES_LONG = "--yes";
        public static final String NO_LONG = "--no";

        // Skip
        public static final String SKIP_LONG = "--skip";
        public static final String SKIP_HELP = "--skip to skip a value.\n";

        // Help
        public static final String HELP_LONG = "--help";
        public static final String HELP = "-h";

        public static final String HELP_TEXT_SHORT = "-h --help to show help message.\n";


        private Commands() {
        }


    }
    public static final String INFO_RETURN_CALL = "Returned to main menu.\n";
    public static final String INFO_SUCCESS = "Success!\n";

    protected abstract String getHelpText();

    protected <T> boolean validateAndSetField(String variableName, Scanner scanner, Function<String, ApplicationValidator.ResultValue<T>> validator, Consumer<T> setter) {
        logger.log(variableName, ApplicationLogger.LogLevel.INFO);
        while (true) {
            var input = scanner.nextLine().trim();
            if (input.equals(EmployeeController.Commands.RETURN_LONG)) {
                logger.log(INFO_RETURN_CALL,
                        ApplicationLogger.LogLevel.INFO);
                return true;
            }
            var result = validator.apply(input);
            if (result.message() != null) {
                logger.log(result.message(), ApplicationLogger.LogLevel.WARNING);
            } else {
                setter.accept(result.result());
                break;
            }

        }
        return false;
    }

    protected  <T> boolean validateAndSetFieldSkippable(String variableName, Scanner scanner, Function<String, ApplicationValidator.ResultValue<T>> validator, Consumer<T> setter) {
        logger.log(variableName, ApplicationLogger.LogLevel.INFO);
        while (true) {
            var input = scanner.nextLine().trim();
            switch (input.toLowerCase()) {
                case EmployeeController.Commands.SKIP_LONG -> {
                    return false;
                }
                case EmployeeController.Commands.RETURN_LONG -> {
                    logger.log(INFO_RETURN_CALL,
                            ApplicationLogger.LogLevel.INFO);
                    return true;
                }
                default -> {
                    var result = validator.apply(input);
                    if (result.message() != null) {
                        logger.log(result.message(), ApplicationLogger.LogLevel.WARNING);
                    } else {
                        setter.accept(result.result());
                        return false;
                    }
                }
            }


        }
    }
}
