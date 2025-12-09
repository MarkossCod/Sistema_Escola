/**
 * Classe de gerenciamento de sessão do professor.
 * Permite login, logout e verificação de sessão ativa.
 */
public class Sessao {

    // Usuário logado atualmente (null se ninguém estiver logado)
    private static Professores usuarioLogado;

    /**
     * Realiza o login do professor.
     * @param p Objeto Professores a ser logado.
     */
    public static void login(Professores p) {
        usuarioLogado = p;
    }

    /**
     * Realiza o logout do professor logado.
     */
    public static void logout() {
        usuarioLogado = null;
        System.out.println("✔ Logout realizado com sucesso.");
    }

    /**
     * Verifica se há um professor logado.
     * @return true se um professor estiver logado, false caso contrário.
     */
    public static boolean isLogado() {
        return usuarioLogado != null;
    }

    /**
     * Retorna o professor logado atualmente.
     * @return Objeto Professores logado ou null se ninguém estiver logado.
     */
    public static Professores getUsuarioLogado() {
        return usuarioLogado;
    }
}
