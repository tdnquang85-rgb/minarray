import java.util.Scanner;

public class Min {
    public static void main(String[] args) {
        // b1 khai bao mang so nguyen voi SIZE phan tu

        int sizeA;
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.print("input Size of array: ");
            sizeA = scanner.nextInt();
            if (sizeA < 0)
                System.out.println("invalid size please enter size of array again!!!");
        } while (sizeA <= 0);
        int[] a = new int[sizeA];
        // b2 nhap gia tri cho mang
        for (int i = 0; i < a.length; i++) {
            System.out.print("a[" + i + "]= ");
            a[i] = scanner.nextInt();
            System.out.println();
        }
        // hien thi mang
        System.out.println("Display array after input value: ");
        for (int i = 0; i < a.length; i++) {
            System.out.print("a[" + i + "]= " + a[i]);

        }
        System.out.println();

        // b3
        int minA = a[0];
        // b4 duyet mang tim minA
        for (int i = 0; i < a.length; i++) {
            if (a[i] < minA)
                minA = a[i];
        }

        // hien thi min
        System.out.println("the min value of array is: " + minA);
        scanner.close();
    }
}