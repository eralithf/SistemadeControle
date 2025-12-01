public abstract class Setor {
    protected String nomeSetor;

    public Setor(String nomeSetor) {
        this.nomeSetor = nomeSetor;
    }

    public String getNomeSetor() { return nomeSetor; }


    public abstract void registrarUsuario(Usuario usuario);
    public abstract Usuario atenderUsuario();
    public abstract void exibirEstado();
}