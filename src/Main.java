import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите количество чисел: ");
        int n = sc.nextInt();

        System.out.println("Введите " + n + " чисел:");


        int minAll = Integer.MAX_VALUE;
        int min3 = Integer.MAX_VALUE;
        int min7 = Integer.MAX_VALUE;
        int min21 = Integer.MAX_VALUE;


        int sMinAll = Integer.MAX_VALUE;
        int sMin3 = Integer.MAX_VALUE;
        int sMin7 = Integer.MAX_VALUE;
        int sMin21 = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();


            if (x < minAll) {
                sMinAll = minAll;
                minAll = x;
            } else if (x < sMinAll) {
                sMinAll = x;
            }


            if (x % 3 == 0) {
                if (x < min3) {
                    sMin3 = min3;
                    min3 = x;
                } else if (x < sMin3) {
                    sMin3 = x;
                }
            }


            if (x % 7 == 0) {
                if (x < min7) {
                    sMin7 = min7;
                    min7 = x;
                } else if (x < sMin7) {
                    sMin7 = x;
                }
            }
            if (x % 21 == 0) {
                if (x < min21) {
                    sMin21 = min21;
                    min21 = x;
                } else if (x < sMin21) {
                    sMin21 = x;
                }
            }
        }


        long result = Long.MAX_VALUE;


        if (min21 != Integer.MAX_VALUE) {
            if (min21 != minAll && minAll != Integer.MAX_VALUE) {
                result = Math.min(result, (long) min21 * minAll);
            } else if (sMinAll != Integer.MAX_VALUE) {
                result = Math.min(result, (long) min21 * sMinAll);
            }
        }


        if (min3 != Integer.MAX_VALUE && min7 != Integer.MAX_VALUE) {
            if (min3 != min7) {
                result = Math.min(result, (long) min3 * min7);
            } else {

                if (sMin3 != Integer.MAX_VALUE) {
                    result = Math.min(result, (long) sMin3 * min7);
                }
                if (sMin7 != Integer.MAX_VALUE) {
                    result = Math.min(result, (long) min3 * sMin7);
                }
            }
        }


        if (sMin21 != Integer.MAX_VALUE) {
            result = Math.min(result, (long) min21 * sMin21);
        }

        if (result == Long.MAX_VALUE) {
            System.out.println("Минимальное произведение, кратное 21: -1");
        } else {
            System.out.println("Минимальное произведение, кратное 21: " + result);
        }
    }
}