import java.util.Scanner;



public class Main {

    final static String ARQUIVO = "clientes.csv";
    public static void main(String[] args) {
        int op;
        do {
            op = menu();
            Atemdimento(op);
        }while (op != 3);


    }

    public static Cliente cadastrarUsuario(){
        String nome = entrarString("Qual o seu nome completo: ");
        String email = entrarString("Qual o seu email: ");
        String senha = entrarString("Qual a senha: ");
        return new Cliente(nome, email, senha);
    }
    public static String entrarString(String msg){
        Scanner entrada = new Scanner(System.in);
        String nome = " ";
        try {
            System.out.print(msg);
            nome = entrada.nextLine();
        }
        catch (Exception e){
            System.out.println("Erro ao entrar String");
        }
        return nome;
    }
    public static int entrarInt(String msg){
        Scanner entrada = new Scanner(System.in);
        int numero = 0;
        do {
            try {
                System.out.print(msg);
                numero = entrada.nextInt();
                if (numero == 1 || numero == 2 || numero == 3) {
                    break;
                }
            }
            catch (Exception e) {
                entrada.next();
                System.out.println("Erro ao entar lado");
            }
        }while (true);
        return numero;
    }
    public static int menu(){
        System.out.println("Menu");
        System.out.println("1 - Cadastrar");
        System.out.println("2 - Login");
        System.out.println("3 - Sair");
        return entrarInt("Escolha uma opcao: ");
    }
    public static void Atemdimento(int op){
        switch (op){
            case 1:
                Cliente cliente = cadastrarUsuario();
                Arquivo.gravarCliente(cliente, ARQUIVO);
                break;
            case 2:
                String email = entrarString("Qual o seu email: ");
                String senha = entrarString("Qual a senha: ");
                Arquivo.login(email, senha, ARQUIVO);
                break;
            case 3:
                System.out.println("Saindo...");
                break;
        }
    }
}
