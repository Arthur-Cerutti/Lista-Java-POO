package L2.ex5;

public class Vetor {
    private String[] elementos;
    private int quantidade;    
    public Vetor(int tamanho){
        this.elementos = new String[tamanho];
        this.quantidade = 0;
    }
    public void insert(String elemento){
        if(quantidade == elementos.length){
            String[] copia =  new String[quantidade+1];
            for(int i = 0; i<quantidade;i++){
                copia[i] = elementos[i];
            }
            elementos = copia;
            elementos[quantidade] = elemento;
            quantidade++;
            return;
        }
        this.elementos[quantidade] = elemento;
        quantidade++;
    }
    public String get(int posicao){
        if(posicao < 0 || posicao>=quantidade){ return null;}
        return elementos[posicao];
    }
    public int size(){ return quantidade;}
}
