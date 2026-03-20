import java.util.Scanner;

public class EntradaDeDados {
    static void main() {
        Scanner sc = new Scanner(System.in);

        String x;
        double y;
        int z;
        char v;
        String s1;


        x = sc.next(); // Entrada de dados string;
        y = sc.nextDouble(); // Entrada de dados double;
        z = sc.nextInt(); // Entrada de dados inteiros;
        v = sc.next().charAt(0);

        s1 = sc.nextLine(); //Ler uma linha inteira de texto ate apertar o enter





        System.out.println(x);

        sc.close();
    }
}

