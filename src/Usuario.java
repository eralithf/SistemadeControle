public class Usuario implements Comparable<Usuario> {
    private String nome;
    private int prioridade;

    public Usuario(String nome, int prioridade) {
        this.nome = nome;
        this.prioridade = prioridade;
    }

    public String getNome() { return nome; }
    public int getPrioridade() { return prioridade; }

    @Override
    public String toString() {
        return nome + " (Prio: " + prioridade + ")";
    }


    @Override
    public int compareTo(Usuario outro) {
        return Integer.compare(this.prioridade, outro.prioridade);
    }
}