public class FirebirdAdapter implements BancoAdapter {
    private Firebird firebird;

    public FirebirdAdapter() {
        this.firebird = new Firebird();
    }

    @Override
    public void conectar() {
        firebird.iniciarConexao();
    }

    @Override
    public void salvar(String dados) {
        firebird.executarInsert(dados);
    }

    @Override
    public void desconectar() {
        firebird.finalizarConexao();
    }
}
