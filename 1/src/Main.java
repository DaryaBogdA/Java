

import java.util.Scanner;
import java.util.Random;
import java.util.HashSet;
import java.util.Set;

class Main {

    public static void main(String[] args) {

        for (String s : args) {
            System.out.println(s);
        }

        exB();
    }

    public static void ex1() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Напиши свое имя");
        String str = scan.nextLine();

        System.out.println("Привет " + str);
    }

    public static void ex3() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Напиши число");
        int num = scan.nextInt();

        Random random = new Random();

        for (int i = 0; i < num; i++) {
            System.out.println(random.nextInt(100));
        }
    }

    public static void ex5() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Напиши числа через пробел");
        String str = scan.nextLine();

        int summa = 0;

        String[] result = str.split(" ");

        for (int i = 0; i < result.length; i++) {
            summa += Integer.parseInt(result[i]);
        }
        System.out.println(summa);
    }

    public static void exB() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Напиши числа через пробел");
        String str = scan.nextLine();

        int summa = 0;

        String[] result = str.split(" ");

        int[] arr = new int[result.length];
        for(int i = 0; i< result.length;i++){
            arr[i] = Integer.parseInt(result[i]);
        }


        System.out.println("Четные");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                System.out.println(arr[i]);
            }
        }
        System.out.println("Не четные");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                System.out.println(arr[i]);
            }
        }
        System.out.println("Числа,которые делятся на 3 или на 9");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 3 == 0 || arr[i] % 9 == 0) {
                System.out.println(arr[i]);
            }
        }

        System.out.println("Числа,которые делятся на 5 и на 7");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 5 == 0 && arr[i] % 7 == 0) {
                System.out.println(arr[i]);
            }
        }

        int n = arr.length;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] < arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }

        System.out.println("Пузырек");
        for (int i = 0; i < arr.length; i++) {
                System.out.println(arr[i]);
        }

        System.out.println("Число в которых нет одинаковых цифр");
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] >99 && arr[i] < 1000){
                has_dupl(arr[i]);
            }
        }
    }

    public static void has_dupl(int number) {
        String str = Integer.toString(number);

        Set<Character> charSet = new HashSet<>();

        for (int i = 0; i < str.length(); i++) {
            charSet.add(str.charAt(i));
        }
        boolean result = str.length() > charSet.size();
        if(!result) {
            System.out.println(number);
        }
    }
}

//5 6 7 4 0 -43 65 23 72 15 34 76 -4 65 7 5