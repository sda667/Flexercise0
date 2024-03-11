package model;

public class ArrayUtil {
    /*
    Utility class to avoid code duplication with Arrays
     */
    public  String arrayToString(String[] array) {
        /*
        Return a string with the values of the array separated by a comma
         */
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < array.length; i++) {
            if (i > 0) {
                builder.append(",");
            }
            builder.append(array[i]);
        }
        return builder.toString();
    }
}