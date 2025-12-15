package br.com.smachvoip.models;

public class audioLivro extends audio{


    private String livro;
    private String autor;
    private String genero;
    private String leitor;
    private int lancamentoLivro;
    private int tempoDeLeitura;

    public String getLivro() {
        return livro;
    }

    public void setLivro(String livro) {
        this.livro = livro;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getLeitor() {
        return leitor;
    }

    public void setLeitor(String leitor) {
        this.leitor = leitor;
    }

    public int getLancamentoLivro() {
        return lancamentoLivro;
    }

    public void setLancamentoLivro(int lancamentoLivro) {
        this.lancamentoLivro = lancamentoLivro;
    }

    public int getTempoDeLeitura() {
        return tempoDeLeitura;
    }

    public void setTempoDeLeitura(int tempoDeLeitura) {
        this.tempoDeLeitura = tempoDeLeitura;
    }

    @Override
    public void reproduzir() {

    }
}
