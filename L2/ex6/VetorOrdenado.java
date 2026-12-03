package L2.ex6;

public class VetorOrdenado {
    private String[] elementos;
    private int quantidade;    
    public VetorOrdenado(int tamanho){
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
        }
        int i = quantidade -1;
        while(i>=0 && elementos[i].compareTo(elemento)>0){
            elementos[i+1] = elementos [i];
            i--;
        }
        this.elementos[i+1] = elemento;
        quantidade++;
    }
    public String get(int posicao){
        if(posicao < 0 || posicao>=quantidade){ return null;}
        return elementos[posicao];
    }
    public VetorOrdenado merge(VetorOrdenado outro){
        VetorOrdenado retorno = new VetorOrdenado(outro.quantidade + this.quantidade);
        for(int i = 0;i<outro.quantidade;i++){
            retorno.insert(outro.elementos[i]);
        }
        for(int i = 0;i<this.quantidade;i++){
            retorno.insert(this.elementos[i]);
        }
        return retorno;
    }
    public int size(){ return quantidade;}
}
