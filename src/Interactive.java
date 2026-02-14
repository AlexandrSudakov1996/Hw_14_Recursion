public class Interactive {
    public static void main(String[] args) {
        System.out.println(sumToN(5));
        System.out.println(countDigits(12345));
        System.out.println(reverse("Hello"));
        System.out.println(isPalindrome(121));
        System.out.println(isPalindrome(123));
        System.out.println(isPalindrome1(121));
        System.out.println(isPalindrome1(123));
        int[] arr = {1, 2, 3, 4, 5, 6};
        System.out.println(countEven(arr));

        System.out.println(power(-2, 9));

        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {1, 4, 3, 10, 5, 3, 3};
        int[] arr3 = {};
        int[] arr4 = {4, 1};

        System.out.println(isSorted(arr1));
        System.out.println(isSorted(arr2));
        System.out.println(isSorted(arr3));
        System.out.println(isSorted(arr4));

        System.out.println(countOccurrences(arr2, 3));

    }

    public static long sumToN(int n) {
        if (n == 1 || n == 0) {
            return 1;
        }
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }

    public static int countDigits(int n) {
        if (n == 0) {
            return 1; // число 0 имеет одну цифру
        }
        int count = 0;
        while (n != 0) {
            n /= 10; // удаляем последнюю цифру
            count++; // увеличиваем счетчик
        }
        return count;
    }

    public static String reverse(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = s.length() - 1; i >= 0; i--) {
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }

    public static boolean isPalindrome(int n) {
        if (n < 0) {
            return false;
        }

        String s = Integer.toString(n);//
        int left = 0;//
        int right = s.length() - 1;

        while (left < right) {//
            if (s.charAt(left) != s.charAt(right)) {//
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    public static boolean isPalindrome1(int n) {
        String s = Integer.toString(n);
        String reversed = reverse(s);
        return s.equals(reversed);
    }

    public static int countEven(int[] arr) {
        if (arr == null || arr.length == 0) {//null и пустой массив
            return 0;
        }
        int count = 0;
        for (int num : arr) {
            if (num % 2 == 0) {
                count++;
            }
        }
        return count;
    }

    public static long power(long x, int n) {
        if (n == 0) {
            return 1;
        }
        if (n < 0) {
            throw new IllegalArgumentException("Exponent must be non-negative");
        }
        if (x == 0 && n == 0) {
            throw new IllegalArgumentException("0^0 is undefined");
        }

        long result = 1;
        for (int i = 0; i < n; i++) {
            result *= x;
        }
        return result;
    }

    public static boolean isSorted(int[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("The array is empty");
            return true;
        }

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                return false;
            }
        }
        return true;
    }

    public static int countOccurrences(int[] arr, int value) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int count = 0;
        for (int num : arr) {
            if (num == value) {
                count++;
            }
        }
        return count;
    }
}