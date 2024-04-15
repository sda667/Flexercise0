package controller;

import view.DatabaseAlertsBoxes;

/**
 * Class for showing error messages to the user when an exception happens
 */
public class DatabaseException extends Exception {

    DatabaseAlertsBoxes alertBox = new DatabaseAlertsBoxes();
    public DatabaseException(){
        super();
    }

    /**
     * Displays an error message to the user
     * @param message message of exception
     */
    public DatabaseException(String message){
        super(message);
        alertBox.showErrorAlert(message);
    }

    /**
     * Displays an error message to the user
     * @param cause cause of exception
     */
    public DatabaseException(Throwable cause){
        super(cause);
        alertBox.showErrorAlert(cause.getMessage());
    }

    /**
     * Displays an error message to the user
     * @param message message of exception
     * @param cause cause of exception
     */
    public DatabaseException(String message, Throwable cause){
        super(message, cause);
        alertBox.showErrorAlert(message);
    }
}
