import java.util.ArrayList;
import java.util.Scanner;

public class SistemaMercadoMelhorado {
    public static void main(String[] args) {
        Menu();
    }

    public static void Menu() {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> nomeProduto = new ArrayList<>();
        ArrayList<Integer> codigoProduto = new ArrayList<>();
        ArrayList<Integer> quantidadesProduto = new ArrayList<>();
        ArrayList<Double> precoProduto = new ArrayList<>();

        while (true) {
            System.out.println("\n1 - Comprar");
            System.out.println("2 - Ver Produtos");
            System.out.println("3 - Cadastrar Produto");
            System.out.println("4 - Sair");
            System.out.print("Escolha: ");

            int escolha;
            try {
                escolha = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida.");
                continue;
            }

            if (escolha == 1) {
                comprarProduto(sc, nomeProduto, codigoProduto, quantidadesProduto, precoProduto);
            } else if (escolha == 2) {
                verProdutos(nomeProduto, quantidadesProduto, precoProduto);
            } else if (escolha == 3) {
                cadastrarProduto(sc, nomeProduto, codigoProduto, quantidadesProduto, precoProduto);
            } else if (escolha == 4) {
                System.out.println("Saindo...");
                break;
            } else {
                System.out.println("Opção inválida.");
            }
        }
    }

    public static void comprarProduto(Scanner sc, ArrayList<String> nomeProduto, ArrayList<Integer> codigoProduto, ArrayList<Integer> quantidadesProduto, ArrayList<Double> precoProduto) {
        System.out.print("Código de barras: ");
        int cod;
        try {
            cod = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Código inválido.");
            return;
        }

        boolean encontrado = false;

        for (int i = 0; i < nomeProduto.size(); i++) {
            if (cod == codigoProduto.get(i)) {
                encontrado = true;
                if (quantidadesProduto.get(i) == 0) {
                    System.out.println("Produto sem estoque.");
                    return;
                }
                while (true) {
                    System.out.print("Qual a quantidade desejada: ");
                    int qtdDesejada;
                    try {
                        qtdDesejada = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Digite um número válido.");
                        continue;
                    }

                    if (qtdDesejada <= 0) {
                        System.out.println("A quantidade deve ser maior que zero.");
                    } else if (qtdDesejada > quantidadesProduto.get(i)) {
                        System.out.println("Quantidade em estoque insuficiente. Temos apenas " + quantidadesProduto.get(i) + " unidades.");
                    } else {
                        int estoqueAtual = quantidadesProduto.get(i) - qtdDesejada;
                        quantidadesProduto.set(i, estoqueAtual);

                        double totalCompra = qtdDesejada * precoProduto.get(i);

                        System.out.println("Compra realizada: " + nomeProduto.get(i) + " x " + qtdDesejada);
                        System.out.println("Valor por unidade: R$" + precoProduto.get(i));
                        System.out.println("Total da compra: R$" + totalCompra);
                        break;
                    }
                }
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Produto não encontrado.");
        }
    }

    public static void verProdutos(ArrayList<String> nomeProduto, ArrayList<Integer> quantidadesProduto, ArrayList<Double> precoProduto) {
        if (nomeProduto.size() == 0) {
            System.out.println("Estoque vazio.");
        } else {
            for (int i = 0; i < nomeProduto.size(); i++) {
                System.out.println("Nome: " + nomeProduto.get(i) +
                        " | Quantidade: " + quantidadesProduto.get(i) +
                        " | Preço: R$" + precoProduto.get(i));
            }
        }
    }

    public static void cadastrarProduto(Scanner sc, ArrayList<String> nomeProduto, ArrayList<Integer> codigoProduto, ArrayList<Integer> quantidadesProduto, ArrayList<Double> precoProduto) {
        System.out.print("Código de barras: ");
        int cod;
        try {
            cod = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Código inválido.");
            return;
        }

        for (int i = 0; i < codigoProduto.size(); i++) {
            if (cod == codigoProduto.get(i)) {
                System.out.println("Produto já cadastrado: " + nomeProduto.get(i));

                System.out.print("Quantidade adicional: ");
                try {
                    int adicional = Integer.parseInt(sc.nextLine());
                    if (adicional < 0) {
                        System.out.println("Quantidade inválida.");
                        return;
                    }
                    int qtdNova = quantidadesProduto.get(i) + adicional;
                    quantidadesProduto.set(i, qtdNova);
                    System.out.println("Quantidade atualizada. Novo total: " + qtdNova);
                } catch (NumberFormatException e) {
                    System.out.println("Erro: Digite um número válido.");
                }
                return;
            }
        }

        String novoNome;
        while (true) {
            System.out.print("Nome do produto: ");
            novoNome = sc.nextLine().trim();

            boolean nomeExistente = false;
            for (String nome : nomeProduto) {
                if (novoNome.equalsIgnoreCase(nome)) {
                    nomeExistente = true;
                    break;
                }
            }

            if (!nomeExistente) {
                nomeProduto.add(novoNome);
                break;
            } else {
                System.out.println("O nome que você digitou já existe. Digite outro.");
            }
        }

        try {
            System.out.print("Quantidade: ");
            int quantidade = Integer.parseInt(sc.nextLine());
            quantidadesProduto.add(quantidade);

            System.out.print("Preço (use ponto para decimais): ");
            double preco = Double.parseDouble(sc.nextLine());
            precoProduto.add(preco);

            codigoProduto.add(cod);
            System.out.println("Produto cadastrado com sucesso.");
        } catch (NumberFormatException e) {
            System.out.println("Erro: Digite apenas números para quantidade e preço.");
        }
    }
}
