public class MySQL {
    public void conectarServidor() {
        System.out.println("MySQL: banco multi usuário e múltiplas transações conectado");
    }

    public void executarTransacao(String dados) {
        System.out.println("MySQL: transação executada: " + dados);
    }

    public void desconectarServidor() {
        System.out.println("MySQL: conexão encerrada");
    }
}
