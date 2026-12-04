package Time_Jogadores;

import java.util.ArrayList;

public class TIme {
private String nome;
private int Ano;
private ArrayList<Jogadores> time = new ArrayList<>();

public TIme(String nome, int Ano) {
	this.nome = nome;
	this.Ano = Ano;
		
}

public void adicionarJogador(Jogadores jogador) {
	time.add(jogador);
	
	
}

public ArrayList<Jogadores> getEenco(){
	return time;
} 

public void mostrarElenco() {
	System.out.println(time.toString());
	
}



}
