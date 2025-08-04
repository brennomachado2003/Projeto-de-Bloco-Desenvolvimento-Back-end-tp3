import java.io.*;

public class Arquivo {

    public static void gravarCliente(Cliente cliente, String arquivo) {
        File file = new File(arquivo);
        boolean arquivoExiste = file.exists();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, true))) {
            if (!arquivoExiste) {
                bw.write("Nome,Email,Senha");
                bw.newLine();
            }
            String linha = String.format("%s,%s,%s", cliente.getNome(), cliente.getEmail(), cliente.getSenha());
            bw.write(linha);
            bw.newLine();

            System.out.println("Cliente cadastrado com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao gravar cliente: " + e.getMessage());
        }
    }

    public static void login(String email, String senha,String arquivo) {
        boolean logado = false;

        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            boolean primeiraLinha = true;

            while ((linha = br.readLine()) != null) {
                if (primeiraLinha) {
                    primeiraLinha = false;
                    continue;
                }
                String[] dados = linha.split(",");

                if (dados.length >= 3) {
                    String nome = dados[0].trim();
                    String emailArquivo = dados[1].trim();
                    String senhaArquivo = dados[2].trim();

                    if (emailArquivo.equals(email) && senhaArquivo.equals(senha)) {
                        System.out.println("\nCliente logado: " + nome + ", " + emailArquivo + ", " + senhaArquivo);
                        logado = true;
                        break;
                    }
                }
            }

            if (!logado) {
                System.out.println("\nEmail ou senha incorretos.");
            }

        } catch (IOException e) {
            System.out.println("Erro ao tentar fazer login: " + e.getMessage());
        }
    }
}
