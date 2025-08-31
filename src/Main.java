import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a senha:");
        String senha = scanner.nextLine();

        int criterios = 0;

        // 1. Comprimento mínimo
        if (senha.length() >= 8) {
            System.out.println("Comprimento adequado (" + senha.length() + " caracteres)");
            criterios++;
        } else {
            System.out.println("Comprimento insuficiente (" + senha.length() + " caracteres)");
        }

        // 2. Letra maiúscula
        if (senha.matches(".*[A-Z].*")) {
            System.out.println("Contém maiúsculas");
            criterios++;
        } else {
            System.out.println("Não contém maiúsculas");
        }

        // 3. Letra minúscula
        if (senha.matches(".*[a-z].*")) {
            System.out.println("Contém minúsculas");
            criterios++;
        } else {
            System.out.println("Não contém minúsculas");
        }

        // 4. Número
        if (senha.matches(".*[0-9].*")) {
            System.out.println("Contém números");
            criterios++;
        } else {
            System.out.println("Não contém números");
        }

        // 5. Caractere especial
        if (senha.matches(".*[!@#$%^&*].*")) {
            System.out.println("Contém caracteres especiais");
            criterios++;
        } else {
            System.out.println("Não contém caracteres especiais");
        }

        // 6. Sem espaços
        if (!senha.contains(" ")) {
            System.out.println("Sem espaços");
            criterios++;
        } else {
            System.out.println("Contém espaços");
        }

        // 7. Sem sequências simples
        String senhaLower = senha.toLowerCase();
        String[] sequencias = {"123", "abc", "password"};
        boolean temSequencia = false;
        for (String seq : sequencias) {
            if (senhaLower.contains(seq)) {
                temSequencia = true;
                break;
            }
        }
        if (!temSequencia) {
            System.out.println("Sem sequências óbvias");
            criterios++;
        } else {
            System.out.println("Contém sequência óbvia");
        }

        // Resultado final
        System.out.println("Força da senha: " + (criterios >= 6 ? "FORTE" : "FRACA") + " (" + criterios + "/7 critérios)");

        scanner.close();
    }
}
