package controller;

import view.errorMessages.DatabaseAlertsBoxes;

/**
 * Class used for the gestion of database excpetions/errors
 */
public class DatabaseException extends Exception {

    DatabaseAlertsBoxes alertBox = new DatabaseAlertsBoxes();
    public DatabaseException(){
        super();
    }

    /**
     * Up the exception to the parent and call the view to alert the user with a specific message.
     * @param message message of exception
     */
    public DatabaseException(String message){
        super(message);
        alertBox.showErrorAlert(message);
    }

    /**
     * Up the exception to the parent and call the view to show the exception cause to the user
     * @param cause cause of exception
     */
    public DatabaseException(Throwable cause){
        super(cause);
        alertBox.showErrorAlert(cause.getMessage());
    }

    /**
     * Up the exception to the parent and call the view to alert the user with a specific message and the exception cause
     * @param message message of exception
     * @param cause cause of exception
     */
    public DatabaseException(String message, Throwable cause){
        super(message, cause);
        alertBox.showErrorAlert(message + cause.getMessage());
    }
}