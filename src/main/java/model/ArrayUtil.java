package model;

/**
 * Utility class to avoid code duplication with Arrays
 */
public class ArrayUtil {

    /**
     * Return a string with the values of the array separated by a comma
     * @param array Array to be returned as string
     * @return String of the elements of the array
     */
    public  String arrayToString(String[] array) {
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