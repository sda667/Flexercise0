package controller;

import view.errorMessages.DatabaseAlertsBoxes;

/**
 * Class used for the handling of database exceptions/errors
 */
public class DatabaseException extends Exception {

    /**
     * Private default constructor to hide the public one
     */
    public DatabaseException(){
        super();
    }

    /**
     * Up the exception to the parent and call the view to alert the user with a specific message.
     * @param message message of exception
     */
    public DatabaseException(String message){
        super(message);
        DatabaseAlertsBoxes.customDatabaseAccessError(message, true);
    }

    /**
     * Up the exception to the parent and call the view to show the exception cause to the user
     * @param cause cause of exception
     */
    public DatabaseException(Throwable cause){
        super(cause);
        DatabaseAlertsBoxes.customDatabaseAccessError(cause.getMessage(), true);
    }

    /**
     * Up the exception to the parent and call the view to alert the user with a specific message and the exception cause
     * @param message message of exception
     * @param cause cause of exception
     */
    public DatabaseException(String message, Throwable cause){
        super(message, cause);
        DatabaseAlertsBoxes.customDatabaseAccessError(message + cause.getMessage(), true);
    }
}