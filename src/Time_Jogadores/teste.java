package Time_Jogadores;

public class teste {

	public static void main(String[] args) {
		Jogadores marcio = new Jogadores("Marcio", "20/10/2007", 10);
		Jogadores payet = new Jogadores("Payet", "20/10/2006", 11);
		
		TIme Vasco = new TIme("Vasco", 1871);
		
		Vasco.adicionarJogador(marcio);
	
	 Vasco.adicionarJogador(payet);
		Vasco.adicionarJogador(marcio);
		Vasco.mostrarElenco();
		Vasco.getEenco();
	}

}
