import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Enter numbers");
        Scanner scan = new Scanner(System.in);
        String str = scan.nextLine();
        String[] str_arr = str.split(" ");
        int[] numbers = new int[str_arr.length];

        for (int i = 0; i < str_arr.length; i++) {
            numbers[i] = Integer.parseInt(str_arr[i]);
        }

        System.out.println("----------------------------------");
        find_short_and_long(numbers);

        System.out.println("----------------------------------");
        sort(numbers);

        System.out.println("----------------------------------");
        numbers_and_average(numbers);

        System.out.println("----------------------------------");
        numbers_ascending(numbers);
        find_unique_number(numbers);
        find_palindrome(numbers);
    }

    public static void find_short_and_long(int[] numbers) {
        int short_num = numbers[0];
        int long_num = numbers[0];
        int short_num_length = String.valueOf(Math.abs(numbers[0])).length();
        int long_num_length = short_num_length;

        for (int num : numbers) {
            int length = String.valueOf(Math.abs(num)).length();

            if (length < short_num_length) {
                short_num = num;
                short_num_length = length;
            }
            if (length > long_num_length) {
                long_num = num;
                long_num_length = length;
            }
        }

        System.out.println("Короткое число " + short_num + " длина " + short_num_length);
        System.out.println("Длинное число " + long_num + " длина " + long_num_length);
    }

    public static void sort(int[] numbers) {
        Integer[] nums = new Integer[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            nums[i] = numbers[i];
        }

        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = 0; j < nums.length - i - 1; j++) {
                int lenA = String.valueOf(Math.abs(nums[j])).length();
                int lenB = String.valueOf(Math.abs(nums[j + 1])).length();
                if (lenA > lenB) {
                    int tmp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = tmp;
                }
            }
        }
        System.out.print("По возрастанию ");
        for (int n : nums) {
            System.out.print(n + " ");
        }
        System.out.println();

        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = 0; j < nums.length - i - 1; j++) {
                int lenA = String.valueOf(Math.abs(nums[j])).length();
                int lenB = String.valueOf(Math.abs(nums[j + 1])).length();
                if (lenA < lenB) {
                    int tmp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = tmp;
                }
            }
        }
        System.out.print("По убыванию ");
        for (int n : nums) {
            System.out.print(n + " ");
        }
        System.out.println();
    }


    public static void numbers_and_average(int[] numbers) {
        int all_length = 0;
        for (int num : numbers) {
            all_length += String.valueOf(Math.abs(num)).length();
        }
        double average_length = (double) all_length / numbers.length;

        System.out.println("Средняя длина " + average_length);
        System.out.println("Числа с длиной меньше средней ");
        for (int num : numbers) {
            int length = String.valueOf(Math.abs(num)).length();
            if (length < average_length) {
                System.out.println("Число " + num + " длина " + length);
            }
        }
        System.out.println();
        System.out.println("Числа с длиной больше средней ");
        for (int num : numbers) {
            int length = String.valueOf(Math.abs(num)).length();
            if (length > average_length) {
                System.out.println("Число " + num + " длина " + length);
            }
        }
        System.out.println();
    }


    public static void numbers_ascending(int[] numbers) {
        for (int num : numbers) {
            if (has_ascending(Math.abs(num))) {
                System.out.println("Число по возрастания: " + num);
                return;
            }
        }
        System.out.println("Нет");
    }

    public static void find_unique_number(int[] numbers) {
        for (int num : numbers) {
            if (has_unique_digits(Math.abs(num))) {
                System.out.println("Число из разных цифр: " + num);
                return;
            }
        }
        System.out.println("Нет");
    }

    public static void find_palindrome(int[] numbers) {
        List<Integer> palindromes = new ArrayList<>();

        for (int num : numbers) {
            if (is_palindrome(Math.abs(num))) {
                palindromes.add(num);
            }
        }

        if (!palindromes.isEmpty()) {
            System.out.println("Число палиндром " + palindromes.get(0));
        } else {
            System.out.println("Нет");
        }
    }

    private static boolean has_ascending(int num) {
        String num_str = String.valueOf(num);
        if (num_str.length() < 2) {
            return false;
        }
        ;

        for (int i = 0; i < num_str.length() - 1; i++) {
            if (num_str.charAt(i) >= num_str.charAt(i + 1)) {
                return false;
            }
        }
        return true;
    }

    private static boolean has_unique_digits(int num) {
        String num_str = String.valueOf(num);
        Set<Character> digits = new HashSet<>();
        for (char c : num_str.toCharArray()) {
            if (!digits.add(c)) {
                return false;
            }
        }
        return true;
    }

    private static boolean is_palindrome(int num) {
        String num_str = String.valueOf(num);
        return num_str.equals(new StringBuilder(num_str).reverse().toString());
    }
}
//234 1338 5665 456 02346 284396 658495969 483 5 43