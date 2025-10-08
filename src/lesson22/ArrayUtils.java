package lesson22;

public class ArrayUtils {

//    Метод, который принимает 2 массива и возвращающий тру если одинаковые.
    public static <T> boolean  isEqual(T[] array1, T[] array2){
        if (array1.length != array2.length) {
            return false;
        }
        for (int i = 0; i < array1.length; i++) {
            if (array1[i] != array2[i]) {
                return false;
            }
        }
        return true;
    }

}
