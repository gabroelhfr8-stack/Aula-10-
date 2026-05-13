public class MySQLAdapter implements BancoAdapter {
    private MySQL mysql;

    public MySQLAdapter() {
        this.mysql = new MySQL();
    }

    @Override
    public void conectar() {
        mysql.conectarServidor();
    }

    @Override
    public void salvar(String dados) {
        mysql.executarTransacao(dados);
    }

    @Override
    public void desconectar() {
        mysql.desconectarServidor();
    }
}
