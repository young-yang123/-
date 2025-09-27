public class PrimeNumbers {
    // 判断一个数是否为素数
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        if (n <= 3) {
            return true;
        }
        if (n % 2 == 0 || n % 3 == 0) {
            return false;
        }
        int i = 5;
        while (i * i <= n) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
            i += 6;
        }
        return true;
    }

    public static void main(String[] args) {
        int count = 0;
        for (int i = 2; i <= 20000; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
                count++;
                if (count % 5 == 0) {
                    System.out.println();
                }
            }
        }
        System.out.println("\n最费时的函数通常是isPrime，因为它需要对每个数进行多次取模运算来判断是否为素数。");
        System.out.println("改进方法：可以使用埃拉托斯特尼筛法，这种方法通过标记非素数的倍数来找出素数，效率比逐个判断更高。");
    }
}