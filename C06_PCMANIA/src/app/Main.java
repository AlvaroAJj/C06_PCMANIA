package app;

import cliente.Cliente;
import produto.Computador;
import produto.HardwareBasico;
import produto.MemoriaUSB;
import produto.SistemaOperacional;
import util.ProcessarPedido;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Álvaro Júlio César Belarmino", "111.222.333-60");

        final int MATRICULA = 180;
        final float PRECO1 = MATRICULA;           // 180
        final float PRECO2 = MATRICULA + 1234;    // 1414
        final float PRECO3 = MATRICULA + 5678;    // 5858

        // ===== Promoções =====
        Computador promo1 = new Computador(
                "Apple",
                PRECO1,
                new HardwareBasico("Pentium Core i3", 2200),
                new HardwareBasico("Memória RAM", 8),
                new HardwareBasico("HD", 500),
                new SistemaOperacional("macOS Sequoia", 64),
                new MemoriaUSB("Pen-drive", 16)
        );

        Computador promo2 = new Computador(
                "Samsung",
                PRECO2,
                new HardwareBasico("Pentium Core i5", 3370),
                new HardwareBasico("Memória RAM", 16),
                new HardwareBasico("HD", 1000),
                new SistemaOperacional("Windows 8", 64),
                new MemoriaUSB("Pen-drive", 32)
        );

        Computador promo3 = new Computador(
                "Dell",
                PRECO3,
                new HardwareBasico("Pentium Core i7", 4500),
                new HardwareBasico("Memória RAM", 32),
                new HardwareBasico("HD", 2000),
                new SistemaOperacional("Windows 10", 64),
                new MemoriaUSB("HD Externo", 1000)
        );

        // ===== Carrinho  =====
        Computador[] carrinho = new Computador[100];
        int qtdCarrinho = 0;

        // ===== "Conversa" com usuario para informar como funciona =====
        Scanner sc = new Scanner(System.in);
        System.out.println("\n==== PCMania ====");
        System.out.println("Digite o código do PC que deseja comprar:");
        System.out.println("1 - Promoção 1 (Apple)   - R$" + String.format("%.2f", PRECO1));
        System.out.println("2 - Promoção 2 (Samsung) - R$" + String.format("%.2f", PRECO2));
        System.out.println("3 - Promoção 3 (Dell)    - R$" + String.format("%.2f", PRECO3));
        System.out.println("0 - Finalizar compra");

        while (true) {
            System.out.print("Código (0-3): ");
            String entrada = sc.nextLine().trim();
            int codigo;
            try {
                codigo = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Tente novamente.");
                continue;
            }

            if (codigo == 0) break;

            switch (codigo) {
                case 1:
                    carrinho[qtdCarrinho++] = promo1;
                    System.out.println("Promoção 1 adicionada ao carrinho.");
                    break;
                case 2:
                    carrinho[qtdCarrinho++] = promo2;
                    System.out.println("Promoção 2 adicionada ao carrinho.");
                    break;
                case 3:
                    carrinho[qtdCarrinho++] = promo3;
                    System.out.println("Promoção 3 adicionada ao carrinho.");
                    break;
                default:
                    System.out.println("Código inválido. Use 0, 1, 2 ou 3.");
            }

            if (qtdCarrinho >= carrinho.length) {
                System.out.println("Carrinho cheio!");
                break;
            }
        }
        sc.close();

        // ===== Resumo =====
        System.out.println("\n==== RESUMO DO PEDIDO ====");
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("CPF: " + cliente.getCpf());

        if (qtdCarrinho == 0) {
            System.out.println("Nenhum PC comprado.");
        } else {
            float total = 0.0f;
            for (int i = 0; i < qtdCarrinho; i++) {
                System.out.println("\nPC #" + (i + 1) + ":");
                System.out.println(carrinho[i].toString());
                total += carrinho[i].getPreco();
            }
            System.out.println("\nTotal da compra: R$" + String.format("%.2f", total));

            ProcessarPedido.processar(carrinho, qtdCarrinho);
        }
    }
}
