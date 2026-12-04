package Time_Jogadores;

public class Jogadores {
private String nomeJ;
private String dataDeNasc;
private int numeroDaCamisa;

public Jogadores(String NomeJ, String Data, int camisa ) {
	this.nomeJ = NomeJ;
	this.dataDeNasc = Data;
	this.numeroDaCamisa = camisa;
	
}

public String getNomeJ() {
	return nomeJ;
}

public String getDataDeNasc() {
	return dataDeNasc;
}

public int getNumeroDaCamisa() {
	return numeroDaCamisa;
}
public String toString() {
	return nomeJ;
	
}

}
