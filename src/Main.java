import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.Scanner;

public final class Main {
    static final String COLOR_ANSI_RED = "\033[31m";
    static final String COLOR_ANSI_GREEN = "\033[32m";
    static final String COLOR_ANSI_BLUE = "\033[34m";
    static final String COLOR_ANSI_YELLOW = "\033[33m";
    static final String COLOR_ANSI_FIOL = "\033[35m";
    static final String COLOR_ANSI_RESET = "\033[0m";

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int task = 0;
        String math = "Sin";
        do {
            System.out.println("\n!-Welcome to the labor 5");
            System.out.printf("%-40s %s\n", "Start work: ", COLOR_ANSI_YELLOW + "-- 1" + COLOR_ANSI_RESET);
            System.out.printf("%-40s %s\n", "Exit", COLOR_ANSI_YELLOW + "-- 0" + COLOR_ANSI_RESET);
            System.out.print("\n!-Enter the task: ");
            task = scan.nextInt();
            System.out.printf("%-40s %s\n", "int", COLOR_ANSI_BLUE + "-- 1" + COLOR_ANSI_RESET);
            System.out.printf("%-40s %s\n", "double", COLOR_ANSI_BLUE + "-- 2" + COLOR_ANSI_RESET);
            System.out.printf("%-40s %s\n", "long", COLOR_ANSI_BLUE + "-- 3" + COLOR_ANSI_RESET);
            System.out.printf("%-40s %s\n", "float", COLOR_ANSI_BLUE + "-- 4" + COLOR_ANSI_RESET);
            System.out.print("\nChoose type of data: ");
            task = scan.nextInt();
            System.out.print("Enter math operation (sin): ");
            math = scan.next();

            System.out.println("(x / n)");
            System.out.print("Enter x: ");
            switch (task){
                case 1: {
                    int x = scan.nextInt();
                    System.out.print("Enter n: ");
                    int n = scan.nextInt();
                    Integer res = MathCalculating(x, n, math);
                    System.out.println(math + "(" + COLOR_ANSI_GREEN + x + COLOR_ANSI_RESET + "/" + COLOR_ANSI_GREEN + n + COLOR_ANSI_RESET + ") = " + COLOR_ANSI_FIOL + res + COLOR_ANSI_RESET);
                    break;
                }
                case 2: {
                    double x = scan.nextDouble();
                    System.out.print("Enter n: ");
                    double n = scan.nextDouble();
                    Double res = MathCalculating(x, n, math);
                    System.out.println(math + "(" + COLOR_ANSI_GREEN + x + COLOR_ANSI_RESET + "/" + COLOR_ANSI_GREEN + n + COLOR_ANSI_RESET + ") = " + COLOR_ANSI_FIOL + res + COLOR_ANSI_RESET);
                    break;
                }
                case 3: {
                    long x = scan.nextLong();
                    System.out.print("Enter n: ");
                    long n = scan.nextLong();
                    Long res = MathCalculating(x, n, math);
                    System.out.println(math + "(" + COLOR_ANSI_GREEN + x + COLOR_ANSI_RESET + "/" + COLOR_ANSI_GREEN + n + COLOR_ANSI_RESET + ") = " + COLOR_ANSI_FIOL + res + COLOR_ANSI_RESET);
                    break;
                }
                case 4: {
                    float x = scan.nextFloat();
                    System.out.print("Enter n: ");
                    float n = scan.nextFloat();
                    Float res = MathCalculating(x, n, math);
                    System.out.println(math + "(" + COLOR_ANSI_GREEN + x + COLOR_ANSI_RESET + "/" + COLOR_ANSI_GREEN + n + COLOR_ANSI_RESET + ") = " + COLOR_ANSI_FIOL + res + COLOR_ANSI_RESET);
                    break;
                }
            }
        } while(task != 0);
    }

    @SuppressWarnings("unchecked")
    public static <T extends Number> T MathCalculating(T x, T n, String function) {

        double valX = x.doubleValue();
        double valN = n.doubleValue();

        if (valN == 0) throw new ArithmeticException("Divide on zero");

        double resRaw = 0;
        if (function.equalsIgnoreCase("sin")) {
            resRaw = Math.sin(valX / valN);
        }
        else if (function.equalsIgnoreCase("tan")) {
            resRaw = Math.tan(valX / valN);
        }
        else if (function.equalsIgnoreCase("cos")) {
            resRaw = Math.cos(valX / valN);
        }
        else if (function.equalsIgnoreCase("ctan")) {
            resRaw = 1.0 / Math.tan(valX / valN);
        }

        BigDecimal resScale = BigDecimal.valueOf(resRaw).setScale(15, RoundingMode.HALF_UP);

        if (x instanceof Integer) return (T) (Integer) (int) resScale.doubleValue();
        else if (x instanceof Double) return  (T) (Double) resScale.doubleValue();
        else if (x instanceof Float) return (T) (Float) (float) resScale.doubleValue();
        else if (x instanceof Long) return (T) (Long) (long) resScale.doubleValue();

        return null;
    }

}
