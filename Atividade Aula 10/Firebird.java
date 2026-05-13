public class Firebird {
    public void iniciarConexao() {
        System.out.println("Firebird: banco multi usuário e transação única conectado");
    }

    public void executarInsert(String dados) {
        System.out.println("Firebird: dados inseridos: " + dados);
    }

    public void finalizarConexao() {
        System.out.println("Firebird: conexão encerrada");
    }
}
