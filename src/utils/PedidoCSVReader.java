package utils;
import model.Pedido;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class PedidoCSVReader {
    public static void lerPedidos() {
        try (BufferedReader reader = new BufferedReader(new FileReader("pedidos.csv"))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] dados = linha.split(",");
                Pedido pedido = new Pedido(
                        Integer.parseInt(dados[0]),
                        dados[1],
                        Double.parseDouble(dados[2]),
                        dados[3]
                );
                System.out.println("Pedido lido: " + pedido.getProduto() + " - R$" + pedido.getPreco() + "Status: " + pedido.getStatus());
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler pedidos: " + e.getMessage());
        }
    }
}
