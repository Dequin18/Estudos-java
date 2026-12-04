package Ass_comp_Agreg;


import java.util.ArrayList;

public class comp_agreg {

	public static void main(String[] args) {
		casa My = new casa();
		My.listarComodos();

	}

}


class comodos{
	public String comodo;
	public comodos(String nome) {
 this.comodo = nome;
		
 
	}
	
	public String toString() {
		return comodo;
		
	}
}

class casa{
	ArrayList<comodos> listcomodos = new ArrayList<>();
	comodos Quarto = new comodos("Quarto");
	comodos sala = new comodos("Sala");
		public casa() {
			listcomodos.add(Quarto);
			listcomodos.add(sala);
			
		}
	
	public void listarComodos(){
		System.out.println(listcomodos.toString());
	}
	
	
	
	
}