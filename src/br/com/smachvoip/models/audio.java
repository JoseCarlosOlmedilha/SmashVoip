package br.com.smachvoip.models;

public class audio implements reprodutorAudio{

    private String nome;
    private double tempoDeExecucao;
    private String Formato;
    private int quantidadeDeReproducao;
    private int quantidadeCurtida;
    private double somaDeNota;
    private int quantidadeDeNotas;

    public double getTempoDeExecucao() {
        return tempoDeExecucao;
    }

    public void setTempoDeExecucao(double tempoDeExecucao) {
        this.tempoDeExecucao = tempoDeExecucao;
    }

    public String getFormato() {
        return Formato;
    }

    public void setFormato(String formato) {
        Formato = formato;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void curtida(){
        this.quantidadeCurtida++;
    }

    public void nota(double nota){
        this.somaDeNota+=nota;
        this.quantidadeDeNotas++;
    }

    public double mediaNota(){
        double media = this.somaDeNota/this.quantidadeDeNotas;
        return media;
    }

    public void classificacaoNota(double media){

        if(media <= 0){
            System.out.println("Zero Estrelas");
        } else if (media > 0 && media <= 2) {
            System.out.println("Uma Estrala");
        } else if (media > 2 && media <= 4) {
            System.out.println("Duas Estralas");
        }else if (media > 4 && media <= 6){
            System.out.println("Tres Estralas");
        }else if (media > 6 && media <= 8){
            System.out.println("Quatro Estralas");
        }else {
            System.out.println("Cinco Estralas");
        }

    }

    @Override
    public void reproduzir() {
        System.out.println("Reproduziendo audio " + this.nome);
        quantidadeDeReproducao++;
    }


}
