import java.util.Scanner;
import java.util.ArrayList;

public class Principal {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        final double SALARIO_BASE = 2000.00;

        ArrayList<Colaborador> lista = new ArrayList<>();

        int opcao = -1;

        do {

            System.out.println(" FOLHA DE PAGAMENTO ");
            System.out.println("1 - Cadastrar Colaborador Padrão");
            System.out.println("2 - Cadastrar Colaborador Comissionado");
            System.out.println("3 - Cadastrar Colaborador Produção");
            System.out.println("4 - Gerar Folha de Pagamento");
            System.out.println("5 - Exibir Resumo da Folha");
            System.out.println("0 - Sair");

            System.out.print("Escolha uma opção: ");
            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("Digite a matrícula: ");
                    int matricula = entrada.nextInt();
                    entrada.nextLine();

                    System.out.print("Digite o nome: ");
                    String nome = entrada.nextLine();

                    ColaboradorPadrao padrao =
                            new ColaboradorPadrao(
                                    matricula, nome, SALARIO_BASE);

                    lista.add(padrao);

                    System.out.println("Colaborador cadastrado!");

                    break;

                case 2:

                    System.out.print("Digite a matrícula: ");
                    matricula = entrada.nextInt();
                    entrada.nextLine();

                    System.out.print("Digite o nome: ");
                    nome = entrada.nextLine();

                    System.out.print("Digite o valor das vendas: ");
                    double vendas = entrada.nextDouble();

                    System.out.print("Digite o percentual de comissão: ");
                    double percentual = entrada.nextDouble();

                    ColaboradorComissionado comissionado =
                            new ColaboradorComissionado(
                                    matricula, nome, SALARIO_BASE,
                                    vendas, percentual);

                    lista.add(comissionado);

                    System.out.println("Colaborador cadastrado!");

                    break;

                case 3:

                    System.out.print("Digite a matrícula: ");
                    matricula = entrada.nextInt();
                    entrada.nextLine();

                    System.out.print("Digite o nome: ");
                    nome = entrada.nextLine();

                    System.out.print("Digite a quantidade de peças: ");
                    int pecas = entrada.nextInt();

                    System.out.print("Digite o valor por peça: ");
                    double valorPeca = entrada.nextDouble();

                    ColaboradorProducao producao =
                            new ColaboradorProducao(
                                    matricula, nome, SALARIO_BASE,
                                    pecas, valorPeca);

                    lista.add(producao);

                    System.out.println("Colaborador cadastrado!");

                    break;

                case 4:

                    if (lista.isEmpty()) {

                        System.out.println("Nenhum colaborador cadastrado!");

                    } else {

                        double total = 0;

                        System.out.println(" FOLHA DE PAGAMENTO ");

                        for (Colaborador c : lista) {

                            System.out.println("--------------------------");

                            System.out.println("Matrícula: " + c.getMatricula());
                            System.out.println("Nome: " + c.getNome());
                            System.out.println("Tipo: " + c.getTipo());

                            System.out.printf("Salário Base: R$ %.2f%n",
                                    c.getSalarioBase());

                            System.out.printf("Benefício adicional: R$ %.2f%n",
                                    c.calcularBeneficio());

                            System.out.printf("Salário Final: R$ %.2f%n",
                                    c.calcularSalarioFinal());

                            total = total + c.calcularSalarioFinal();
                        }

                        System.out.printf("Total da folha: R$ %.2f%n", total);
                    }

                    break;

                case 5:

                    if (lista.isEmpty()) {

                        System.out.println("Nenhum colaborador cadastrado!");

                    } else {

                        int quantidade = lista.size();

                        double total = 0;

                        for (Colaborador c : lista) {

                            total = total + c.calcularSalarioFinal();
                        }

                        double media = total / quantidade;

                        System.out.println(" RESUMO DA FOLHA ");

                        System.out.println("Quantidade de colaboradores: "
                                + quantidade);

                        System.out.printf("Total da folha: R$ %.2f%n", total);

                        System.out.printf("Média salarial: R$ %.2f%n", media);
                    }

                    break;

                case 0:

                    System.out.println("Programa encerrado!");

                    break;

                default:

                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        entrada.close();
    }
}