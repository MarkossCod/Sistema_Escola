import java.util.Scanner;

public class Mainprofessores {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProfessoresDAO dao = new ProfessoresDAO();

        // ============================
        // LOGIN DO PROFESSOR
        // ============================
        System.out.println("=== LOGIN DO PROFESSOR ===");

        System.out.print("Login: ");
        String login = sc.nextLine();

        System.out.print("Senha: ");
        String senha = sc.nextLine();

        Professores professorLogado = dao.autenticar(login, senha);

        if (professorLogado == null) {
            System.out.println("❌ Login ou senha incorretos. Encerrando o sistema.");
            return;
        }

        Sessao.login(professorLogado);
        System.out.println("✔ Login bem-sucedido! Bem-vindo, " + professorLogado.getNome());


        // ============================
        // MENU PRINCIPAL
        // ============================
        int op;

        do {
            System.out.println("\n=== MENU PROFESSORES ===");
            System.out.println("1 - Cadastrar professor");
            System.out.println("2 - Listar professores");
            System.out.println("3 - Atualizar professor");
            System.out.println("4 - Deletar professor");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            op = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (op) {

                case 1:
                    cadastrarProfessor(sc, dao);
                    break;

                case 2:
                    listarProfessores(dao);
                    break;

                case 3:
                    atualizarProfessor(sc, dao);
                    break;

                case 4:
                    deletarProfessor(sc, dao);
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (op != 0);

        Sessao.logout();
        sc.close();
    }

    // ===========================================
    // MÉTODOS DO MENU
    // ===========================================

    private static void cadastrarProfessor(Scanner sc, ProfessoresDAO dao) {

        if (!Sessao.isLogado()) {
            System.out.println("❌ Ação negada! Faça login primeiro.");
            return;
        }

        System.out.println("\n=== CADASTRO DE PROFESSOR ===");

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Estado: ");
        String estado = sc.nextLine();

        System.out.print("Cidade: ");
        String cidade = sc.nextLine();

        System.out.print("Estado civil: ");
        String estadoCivil = sc.nextLine();

        System.out.print("Matéria responsável: ");
        String materia = sc.nextLine();

        System.out.print("Login: ");
        String login = sc.nextLine();

        System.out.print("Senha: ");
        String senha = sc.nextLine();

        Professores novo = new Professores(
                nome, email, estado, cidade, estadoCivil, materia, login, senha
        );

        dao.inserir(novo);
    }

    private static void listarProfessores(ProfessoresDAO dao) {

        if (!Sessao.isLogado()) {
            System.out.println("❌ Ação negada! Faça login primeiro.");
            return;
        }

        System.out.println("\n=== LISTA DE PROFESSORES ===");

        for (Professores p : dao.listar()) {
            System.out.println(
                    p.getId() + " - " +
                            p.getNome() + " - " +
                            p.getEmail() + " - " +
                            p.getEstado() + " - " +
                            p.getCidade() + " - " +
                            p.getEstado_civil() + " - " +
                            p.getMateria_responsavel()
            );
        }
    }

    private static void atualizarProfessor(Scanner sc, ProfessoresDAO dao) {

        if (!Sessao.isLogado()) {
            System.out.println("❌ Ação negada! Faça login primeiro.");
            return;
        }

        System.out.println("\n=== ATUALIZAR PROFESSOR ===");

        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Novo nome: ");
        String nome = sc.nextLine();

        System.out.print("Novo email: ");
        String email = sc.nextLine();

        System.out.print("Novo estado: ");
        String estado = sc.nextLine();

        System.out.print("Nova cidade: ");
        String cidade = sc.nextLine();

        System.out.print("Novo estado civil: ");
        String estadoCivil = sc.nextLine();

        System.out.print("Nova matéria responsável: ");
        String materia = sc.nextLine();

        System.out.print("Novo login: ");
        String login = sc.nextLine();

        System.out.print("Nova senha: ");
        String senha = sc.nextLine();

        Professores atualizado = new Professores(
                id, nome, email, estado, cidade, estadoCivil, materia, login, senha
        );

        dao.atualizar(atualizado);
    }

    private static void deletarProfessor(Scanner sc, ProfessoresDAO dao) {

        if (!Sessao.isLogado()) {
            System.out.println("❌ Ação negada! Faça login primeiro.");
            return;
        }

        System.out.println("\n=== DELETAR PROFESSOR ===");

        System.out.print("ID: ");
        int id = sc.nextInt();

        dao.deletar(id);
    }
}
