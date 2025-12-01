import java.util.LinkedList;
import java.util.Queue;

public class CentralSuporte extends Setor {
    private Queue<Usuario> fila;

    public CentralSuporte() {
        super("Central de Suporte");
        this.fila = new LinkedList<>();
    }

    @Override
    public void registrarUsuario(Usuario usuario) {
        fila.add(usuario);
        System.out.println("[Suporte] " + usuario.getNome() + " entrou na fila.");
    }

    @Override
    public Usuario atenderUsuario() {
        return fila.poll();
    }

    @Override
    public void exibirEstado() {
        System.out.println("Fila Suporte: " + fila);
    }
}