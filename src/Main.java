import model.Pedido;
import utils.PedidoCSVReader;
import utils.PedidoCSVWriter;

public class Main {
    public static void main(String[] args) {

        //Produtos teste
        Pedido pedido1 = new Pedido(1, "Notebook", 4599.90, "Confirmado");
        Pedido pedido2 = new Pedido(2, "Teclado", 499.90, "Pendente");
        Pedido pedido3 = new Pedido(3, "Mouse", 699.90, "Pendente");

        PedidoCSVWriter.salvarPedido(pedido1);
        PedidoCSVWriter.salvarPedido(pedido2);
        PedidoCSVWriter.salvarPedido(pedido3);

        System.out.println("\nLendo pedidos do CSV:");
        PedidoCSVReader.lerPedidos();
    }
}
