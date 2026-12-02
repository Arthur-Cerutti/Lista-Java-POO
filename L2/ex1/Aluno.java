package L2.ex1;
public class Aluno {
    //atributos
    private String matricula;
    private String nome;
    private double nota1;
    private double nota2;
    private double notaTrabalho;
    //construtor
    public Aluno(String matricula, String nome, double nota1, double nota2, double notaTrabalho){
        this.matricula = matricula;
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.notaTrabalho = notaTrabalho;
    }
    //metodo media
    public double media(){
        return (nota1*2.5 + nota2*2.5 + notaTrabalho*2)/7;
    }
    //metodo da necessidade de final
    public double finalNecessaria(){
        double m = media();
        if(m>=7){
            return  0;
        }
        return  10-m;
    }
    //getters
    public String getNome(){return nome;}
    public String getMatricula(){return matricula;}
    public double getNota1(){return nota1;}
    public double getNota2(){return nota2;}
    public double getNotaTrabalho(){return notaTrabalho;}
}