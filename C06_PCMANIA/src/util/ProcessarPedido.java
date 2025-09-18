package util;

import produto.Computador;

public class ProcessarPedido {
    public static void processar(Computador[] pedidos, int qtd) {
        System.out.println("Pedido enviado...");
        System.out.println("Quantidade de PCs no pedido: " + qtd);
    }
}
