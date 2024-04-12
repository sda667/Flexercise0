package controller;

import view.DatabaseAlertsBoxes;

public class DatabaseException extends Exception{

    DatabaseAlertsBoxes alertBox = new DatabaseAlertsBoxes();
    public DatabaseException(){
        super();
    }

    public DatabaseException(String message){
        super(message);
        alertBox.showErrorAlert(message);
    }

    public DatabaseException(Throwable cause){
        super(cause);
        alertBox.showErrorAlert("An unexpected error occured");
    }

    public DatabaseException(String message, Throwable cause){
        super(message, cause);
        alertBox.showErrorAlert(message);
    }
}
