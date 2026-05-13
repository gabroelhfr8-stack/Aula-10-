public class Paradox {
    public void abrirArquivo() {
        System.out.println("Paradox: banco single usuário e transação única conectado");
    }

    public void gravarRegistro(String dados) {
        System.out.println("Paradox: registro salvo: " + dados);
    }

    public void fecharArquivo() {
        System.out.println("Paradox: conexão encerrada");
    }
}
