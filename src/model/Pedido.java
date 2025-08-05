package model;

public class Pedido {

    private int id;
    private String produto;
    private double preco;
    private String status;

    public Pedido(int id, String produto, double preco, String status) {
        this.id = id;
        this.produto = produto;
        this.preco = preco;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getProduto() {
        return produto;
    }

    public double getPreco() {
        return preco;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return id + "," + produto + "," + preco + "," + status;
    }
}


