package ItensPedidos;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
private int nrMesa;
private int nrPedido;
private double valorTotal;
private itensPedidos pedidos;
private List<itensPedidos> ListaPed = new ArrayList<>();

public Pedido(int mesa, int nrpedido) {
	this.nrMesa = mesa;
	this.nrPedido = nrpedido;
	
}
	
public void adicionarItem(itensPedidos ped) {
	
	ListaPed.add(ped);
	System.out.println("Item adicionado com sucesso");
	valorTotal = ped.getValor() + valorTotal;
	
}

public void ListaDeItens() {
	for (itensPedidos p: ListaPed) {
	System.out.println(p);
	}
System.out.println("Valor total = " + valorTotal);
}




	
}
