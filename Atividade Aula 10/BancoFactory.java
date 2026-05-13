public class BancoFactory {
    public static BancoAdapter criarBanco(PerfilCliente perfil) {
        if (perfil == PerfilCliente.GRATUITO) {
            return new ParadoxAdapter();
        }

        if (perfil == PerfilCliente.BASICO) {
            return new FirebirdAdapter();
        }

        if (perfil == PerfilCliente.ULTIMATE) {
            return new MySQLAdapter();
        }

        return null;
    }
}
