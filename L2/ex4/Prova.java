package L2.ex4;

public class Prova {
    private char[] respostas = new char[15];
    private Gabarito gabarito;
    private int qty;
    
    //construtor
    public Prova(Gabarito qualquer){
        this.gabarito = qualquer;
    }
    //metodos
    public void respostaAluno(char resposta){
        this.respostas[qty] = resposta;
        qty++;
    }

    public int acertos(){
        int qtyAcertos = 0;
        for(int i = 0;i<15;i++){
            if(respostas[i] == gabarito.respostaQuestao(i+1)){
                qtyAcertos++;
            } 
        }
        return qtyAcertos;
    }
    public double nota(){
        int qtyAcertos10 = 0;
        int qtyAcertos5 = 0;
        for(int i = 0;i<10;i++){
            if(respostas[i] == gabarito.respostaQuestao(i+1)){
                qtyAcertos10++;
            } 
        }
        for(int i = 10;i<15;i++){
            if(respostas[i] == gabarito.respostaQuestao(i+1)){
                qtyAcertos5++;
            } 
        }
        return (qtyAcertos10*0.5 + qtyAcertos5*1);
    }
    public double maior(Prova outro){
        if(this.acertos() == outro.acertos()){
            if(this.nota() == outro.nota()){
                return this.nota();
            }
            else if(this.nota()>outro.nota()){
                return this.nota();
            }
            else{return outro.nota();}
        }
        else if(this.acertos()>outro.acertos()){
            return this.nota();
        }
        else{return outro.nota();}
    }
}
