import java.util.Scanner;

class Program {


    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.print("ГОНИ-ка 4 числа ");
        int c = in.nextInt();
        int b = in.nextInt();
        int d = in.nextInt();
        int v = in.nextInt();

        System.out.printf( "%d\u0020%d\u0020%d\u0020%d", c, b, d, v);
        in.close();

    }
}