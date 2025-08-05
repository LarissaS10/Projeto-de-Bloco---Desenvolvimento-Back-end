package utils;
import model.Pedido;
import java.io.FileWriter;
import java.io.IOException;

public class PedidoCSVWriter {
    public static void salvarPedido(Pedido pedido) {
        try (FileWriter writer = new FileWriter("pedidos.csv", true)) {
            writer.write(pedido.toString() + "\n");
            System.out.println("Pedido salvo com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao salvar pedido: " + e.getMessage());
        }
    }
}
