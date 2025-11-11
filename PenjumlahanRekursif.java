import java.util.Scanner;

public class PenjumlahanRekursif{
    public PenjumlahanRekursif() {
}

public static int fibonacci(int var0) {
    if (var0 <= 0) {
        return 0;
    } else {
        return var0 == 1 ? 1 : fibonacci(var0 - 1) + fibonacci(var0 - 2);
    }
}

    public static void main(String[] var0) {
        Scanner var1 = new Scanner(System.in);
        System.out.print("Jumlah deret Fibonacci: ");
        int var2 = var1.nextInt();
        int var3 = 0;
        System.out.print("Deret Fibonacci: ");

        for(int var4 = 0; var4 < var2; ++var4) {
            int var5 = fibonacci(var4);
            var3 += var5;
            System.out.print(var5);
            if (var4 < var2 - 1) {
            System.out.print(" + ");
        }
    }

        System.out.println(" = " + var3);
    }
}
