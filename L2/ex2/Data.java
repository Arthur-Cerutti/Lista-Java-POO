package L2.ex2;
public class Data {
    //atributos
    private int dia;
    private int mes;
    private int ano;
    private String[] nomes = {"Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho", "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"};
    //construtor
    public Data(int dia, int mes, int ano){
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
        if(!verifMes() || !verifDia()){
            this.dia = 1;
            this.mes = 1;
            this.ano = 1;
        }
    }
    //metodo de verificacao do mes
    public boolean verifMes(){
        if(mes>=1 && mes<=12){
            return true;
        }
        return false;
    }
    //metodo de verificacao do dia
    public boolean verifDia(){
        if(mes == 1 || mes == 3 || mes == 5|| mes == 7 || mes == 8 || mes == 10 || mes == 12){
            if(dia<=31 && dia>=1){
                return true;
            }
        }
        if(mes == 2){
            if(isBissexto()){
                if(dia<=29 && dia>=1){
                    return true;
                }
            }
            else{
                if(dia<=28 && dia>=1){
                    return true;
                }            
            }
        }
        if(mes == 4|| mes == 6|| mes == 9|| mes == 11){
            if(dia<=30 && dia>=1){
                return true;
            }
        }
        return false;
    }
    //metodo de verificacao se o ano termina em 00
    public boolean zeroZero(){
        if(ano%100 == 0){
            return true;
        }
        return false;
    }
    //metodo de verificacao se o ano e bissexto
    public boolean isBissexto(){
        int resto = ano%4;
        if(resto == 0){
            if(zeroZero() && ano%400 == 0 ){
                return true;                
            }
            else if(!zeroZero() && ano%4 == 0){
                return true;
            }
        }
        return false;
    }
    public int compara(Data outra){
        if(this.ano == outra.ano && this.dia == outra.dia && this.mes == outra.mes){
            return  0;
        }
        if(this.ano > outra.ano){
            return 1;
        }
        else if(this.ano == outra.ano){
            if(this.mes > outra.mes){
                return 1;
            }
            else if(this.mes == outra.mes){
                if(this.dia > outra.dia){
                    return 1;
                }
            }
        }
        return -1;
    }
    public Data clone(){
        return new Data(dia, mes, ano);
    }
    
    //getters
    public String getDia(){return String.format("%02d", dia);}
    public String getMes(){return String.format("%02d", mes);}
    public String getAno(){return String.format("%04d", ano);}
    public String getMesExtenso(){return nomes[mes - 1];}
}
