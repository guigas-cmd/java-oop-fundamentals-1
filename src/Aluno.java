public class Aluno {
    private String nome;
    private double nota1;
    private double nota2;


    // constructor
    public Aluno(String nome, double nota1, double nota2){
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public String getNome(){
        return nome;
    }


    public double getMedia(){
        return (nota1 + nota2) / 2 ;
    }

    public void output(){
        System.out.printf("Olá aluno %s !! \n" , getNome());
        System.out.printf("nota1 = %.2f || nota2 = %.2f \n" ,nota1, nota2 );
        System.out.printf("Sua média final é %.2f \n" , getMedia());
        if(nota1 >= 6){
            System.out.println("Aprovado meu nobre :) ");
        }
        else{
            System.out.println("Reprovado meu nobre :( ");
        }

    }

    }


