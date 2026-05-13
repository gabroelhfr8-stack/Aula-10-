public class ParadoxAdapter implements BancoAdapter {
    private Paradox paradox;

    public ParadoxAdapter() {
        this.paradox = new Paradox();
    }

    @Override
    public void conectar() {
        paradox.abrirArquivo();
    }

    @Override
    public void salvar(String dados) {
        paradox.gravarRegistro(dados);
    }

    @Override
    public void desconectar() {
        paradox.fecharArquivo();
    }
}
