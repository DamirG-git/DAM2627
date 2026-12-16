package org.dg;

import org.dg.utils.ApplicationLogger;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        var logger = ApplicationLogger.getInstance();
        var commands = new CommandExecutor(logger);
        commands.handleCommands();
    }
}