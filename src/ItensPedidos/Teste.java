package ItensPedidos;

public class Teste {

	public static void main(String[] args) {
		itensPedidos Pao = new itensPedidos("Pao", 5.99);
		itensPedidos queijo = new itensPedidos("QUeirjo", 10.90);
		
		Pedido p1 = new Pedido(5, 132);
		
		p1.adicionarItem(queijo);
		p1.adicionarItem(Pao);

		
		p1.ListaDeItens();
	}

}
