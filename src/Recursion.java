public class Recursion {
    static void main(String[] args) {
        System.out.println(sumToNRecursive(5));
        System.out.println(countDigitsRecursive(12345));
        System.out.println(reverseRecursive("Hello"));
        System.out.println(isPalindromeRecursive(121));
        System.out.println(isPalindromeRecursive(123));
        int[] arr = {1, 2, 3, 4, 5, 6};
        System.out.println(countEvenRecursive(arr));
        System.out.println(powerRecursive(2, 10));
        System.out.println(powerRecursive(3, 0));

        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {1, 4, 3, 10, 5};
        int[] arr3 = {};
        int[] arr4 = {0, 1};

        System.out.println(isSortedRecursive(arr1));
        System.out.println(isSortedRecursive(arr2));
        System.out.println(isSortedRecursive(arr3));
        System.out.println(isSortedRecursive(arr4));
    }

    public static long sumToNRecursive(int n) {
        if (n == 1 || n == 0) {
            return 1;
        }
        return n + sumToNRecursive(n - 1);
    }

    public static int countDigitsRecursive(int n) {
        n = Math.abs(n);// учитываем отрицательные числа

        if (n < 10 || n == 0) {
            return 1;
        }
        return 1 + countDigitsRecursive(n / 10);
    }

    public static String reverseRecursive(String s) {
        if (s.isEmpty()) {//пустая строка
            return s;
        }
        return reverseRecursive(s.substring(1)) + s.charAt(0);//
        // ("ello") + 'H' -> "olle" + 'H' -> "olleH"
    }

    public static boolean isPalindromeRecursive(int n) {
        if (n < 0) {
            return false;
        }
        return n == reverse(n, 0);
    }

    private static int reverse(int n, int acc) {
        if (n == 0) {
            return acc;
        }
        return reverse(n / 10, acc * 10 + n % 10);
        // n % 10 - последняя цифра, acc * 10 - сдвигаем уже перевернутое число влево
    }

    public static int countEvenRecursive(int[] arr) {
        return countEv(arr, 0);
    }

    private static int countEv(int[] arr, int index) {
        if (index >= arr.length) {
            return 0;
        }
        int count = (arr[index] % 2 == 0) ? 1 : 0;// если текущий элемент четный, добавляем 1
        return count + countEv(arr, index + 1);
    }

    public static long powerRecursive(long x, int n) {
        if (x == 0 && n == 0) {
            throw new IllegalArgumentException("0^0 is undefined");
        }
        if (n < 0) {
            throw new IllegalArgumentException("Exponent must be non-negative");
        }
        if (n == 0) {
            return 1;
        }
        return x * powerRecursive(x, n - 1);
    }

    public static boolean isSortedRecursive(int[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("The array is empty");
            return true;
        }

        return isSortedArrayRec(arr, 0);
    }

    public static boolean isSortedArrayRec(int[] arr, int index) {
        if (index >= arr.length - 1) {
            return true;
        }
        if (arr[index] > arr[index + 1]) {
            return false;
        }
        return isSortedArrayRec(arr, index + 1);
    }

    public static int countOccurrencesRecursive(int[] arr, int value) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        return countOcc(arr, value, 0);
    }

    private static int countOcc(int[] arr, int value, int index) {
        if (index >= arr.length) {
            return 0;
        }
        int count = (arr[index] == value) ? 1 : 0;
        return count + countOcc(arr, value, index + 1);
    }

    public static int binarySearchRecursive(int[] arr, int target) {
        // проверяю, что массив вообще есть
        if (arr == null || arr.length == 0) {
            return -1; // тут искать нечего
        }
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                System.out.println("Array is not sorted");
                return -1;
            }
        }

        return binarySearchRec(arr, target, 0, arr.length - 1);
    }

    public static int binarySearchRec(int[] arr, int target, int left, int right) {
        // если левая граница стала больше правой, значит элемента нет
        if (left > right) {
            return -1;
        }

        // нахожу середину (так вроде правильно)
        int mid = left + (right - left) / 2;

        // если нашли — возвращаю индекс
        if (arr[mid] == target) {
            return mid;
        }

        // если искомое меньше середины — идём в левую часть
        if (arr[mid] > target) {
            return binarySearchRec(arr, target, left, mid - 1);
        }

        // иначе идём в правую часть
        return binarySearchRec(arr, target, mid + 1, right);
    }
}
