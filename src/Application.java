import java.util.*;

public class Application {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("digite seu nome: ");
        String name = sc.nextLine();

        System.out.println("digite a nota1: ");
        double grade1 = sc.nextDouble();

        System.out.println("digite a nota2: ");
        double grade2 = sc.nextDouble();

        //object
        Aluno st = new Aluno(name, grade1, grade2);


        st.output();


        sc.close();
    }
}
