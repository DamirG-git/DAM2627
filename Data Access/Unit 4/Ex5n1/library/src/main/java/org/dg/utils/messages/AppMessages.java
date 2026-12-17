package org.dg.utils.messages;

public class AppMessages {

    private AppMessages() {
    }

    //Return
    public static class RentBookMessages {

        private RentBookMessages() {
        }

        public static final String INFO_HELP_LENDING_INST = Messages.get("rent.help");
        public static final String INFO_SUCCESS_CREATED_LENDING = Messages.get("rent.success");


        public static final String WARN_MISSING_ARGS_LENDING = Messages.get("rent.warning.missingArgs");
        public static final String WARN_INPUT_VALIDATION_FAILED = Messages.get("rent.warning.validationFailed");


        public static final String WARN_BOOK_NOT_FOUND_FORMAT_ISBN = Messages.get("rent.warning.bookNotFound");
        public static final String WARN_USER_NOT_FOUND_FORMAT_USERID = Messages.get("rent.warning.userNotFound");
        public static final String WARN_NO_USER_OR_BOOK_FOUND_FORMAT_USERID_ISBN = Messages.get("rent.warning.bookOrUserNotFound");
        public static final String WARN_USER_LENDING_LIMIT_FORMAT_USERID = Messages.get("rent.warning.userLendingLimit");
        public static final String WARN_BOOK_OUT_OF_COPIES_FORMAT_BOOKNAME_BOOKCOPIES_LENTCOUNT = Messages.get("rent.warning.noCopiesAvailable");

    }

    public static class ReturnBooksMessages {

        private ReturnBooksMessages() {
        }

        public static final String INFO_HELP_RETURN_INST = Messages.get("return.help");


        public static final String INFO_SUCCESS_RETURN = Messages.get("return.success");


        public static final String WARN_MISSING_ARGS_RETURN = Messages.get("return.warning.missingArgs");
        public static final String WARN_LENDING_NOT_FOUND_FORMAT_USERID_BOOKNAME = Messages.get("return.warning.lendingNotFound");

        public static final String ERROR_ON_RETURNING_BOOK = Messages.get("return.error.generic");
        public static final String WARN_EX_ON_RETURN = Messages.get("return.error.database");

    }


    public static class ValidationMessages {
        private ValidationMessages() {
        }


        public static final String VALUE_IS_NULL =  Messages.get("validation.value.isNull");
        public static final String VALUE_IS_EMPTY =  Messages.get("validation.value.isEmpty");

        public static final String STR_TOO_SHORT = Messages.get("validation.length.tooShort");
        public static final String STR_TOO_LONG = Messages.get("validation.length.tooLong");
        public static final String STR_INVALID_PATTERN = Messages.get("validation.pattern.invalid");

        public static final String VALUE_INVALID_INT = Messages.get("validation.int.invalid");
        public static final String INT_VALUE_TOO_HIGH = Messages.get("validation.int.tooHigh");
        public static final String INT_VALUE_TOO_LOW = Messages.get("validation.int.tooLow");

        public static final String VALUE_INVALID_PATH = Messages.get("validation.path.invalid");
        public static final String PATH_NOT_EXISTING_FILE = Messages.get("validation.path.notExistingFile");
        public static final String PATH_NOT_REGULAR_FILE = Messages.get("validation.path.notRegularFile");
        public static final String PATH_NOT_READABLE_FILE = Messages.get("validation.path.notReadableFile");
        public static final String VALUE_INVALID_XML_FILE = Messages.get("validation.xml.invalid");
    }
}
