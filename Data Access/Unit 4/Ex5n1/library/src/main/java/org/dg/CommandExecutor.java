package org.dg;

import org.dg.controller.LendingController;
import org.dg.utils.AbstractLogger;
import org.dg.utils.ApplicationLogger;

import java.util.Arrays;
import java.util.Scanner;

public class CommandExecutor extends AbstractLogger {

    public static class Command {
        private Command() {
        }


        public static final String RETURN_LONG = "--return";


        public static final String RENT_LONG = "--rent";

        public static final String HELP_LONG = "--help";
        public static final String HELP = "-h";

        public static final String HELP_TEXT = """
                [Application options]
                    -h --help to show this message.
                    --return <book isbn> <userId> to return a book.
                    --rent <book isbn> <userId> to rent a book for a user.
                
                    --exit to close application.
                """;
    }

    private final LendingController lendingController;

    public CommandExecutor(ApplicationLogger logger) {
        super(logger);
        lendingController = new LendingController(logger);
    }

    public CommandExecutor(ApplicationLogger logger, LendingController lendingController) {
        super(logger);
        this.lendingController = lendingController;
    }


    public static final String WARN_COMMAND_EMPTY = "The input command was empty!";
    public static final String WARN_INVALID_COMMAND = "Provided command is invalid: ";

    public void handleCommands(String[] args) {
        if (args.length < 1) {
            logWarning(WARN_COMMAND_EMPTY);
            return;
        }
        switch (args[0].trim().toLowerCase()) {
            case Command.HELP, Command.HELP_LONG -> logInfo(Command.HELP_TEXT);
            case Command.RETURN_LONG -> lendingController.returnBook(args);
            case Command.RENT_LONG -> lendingController.rentBook(args);
            default -> logWarning(WARN_INVALID_COMMAND + Arrays.toString(args));
        }


    }


}
