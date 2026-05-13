public class Main {
    public static void main(String[] args) {
        PerfilCliente perfil = PerfilCliente.ULTIMATE;

        BancoAdapter banco = BancoFactory.criarBanco(perfil);

        banco.conectar();
        banco.salvar("Venda realizada no sistema");
        banco.desconectar();
    }
}
