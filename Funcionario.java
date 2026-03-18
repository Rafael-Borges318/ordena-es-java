import java.util.Scanner;

class Funcionario {
    String nome;
    double salario;

    Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }
}

 class SistemaFuncionarios {

    // Bubble Sort por salário
    public static void ordenarPorSalario(Funcionario[] f, boolean crescente) {
        for (int i = 0; i < f.length - 1; i++) {
            for (int j = 0; j < f.length - 1 - i; j++) {
                if ((crescente && f[j].salario > f[j + 1].salario) ||
                        (!crescente && f[j].salario < f[j + 1].salario)) {

                    Funcionario temp = f[j];
                    f[j] = f[j + 1];
                    f[j + 1] = temp;
                }
            }
        }
    }

    // Ordenar por nome (alfabético)
    public static void ordenarPorNome(Funcionario[] f) {
        for (int i = 0; i < f.length - 1; i++) {
            for (int j = 0; j < f.length - 1 - i; j++) {
                if (f[j].nome.compareTo(f[j + 1].nome) > 0) {
                    Funcionario temp = f[j];
                    f[j] = f[j + 1];
                    f[j + 1] = temp;
                }
            }
        }
    }

    public static void mostrar(Funcionario[] f) {
        for (Funcionario func : f) {
            System.out.println(func.nome + " - R$ " + func.salario);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Funcionario[] funcionarios = new Funcionario[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Salário: ");
            double salario = sc.nextDouble();
            sc.nextLine();

            funcionarios[i] = new Funcionario(nome, salario);
        }

        ordenarPorSalario(funcionarios, true);
        System.out.println("\nCrescente por salário:");
        mostrar(funcionarios);

        ordenarPorSalario(funcionarios, false);
        System.out.println("Decrescente por salário:");
        mostrar(funcionarios);

        ordenarPorNome(funcionarios);
        System.out.println("Ordem alfabética:");
        mostrar(funcionarios);

        sc.close();
    }
}