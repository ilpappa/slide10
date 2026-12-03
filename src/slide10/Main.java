package slide10;

public class Main {
	
	public static void main(String[] args) {
		
		//Commento github
		ClasseEsterna ce1 = new ClasseEsterna();
		ce1.setAttEsterno("Set Attributo Esterno");
		
		//Errore sintassi non corretta
		//ClasseInterna ci1 = new ClasseInterna();
		//Per istanziare un oggetto della classe interna ci serve un oggetto
		//della classe Esterna ce1, bisogna sapere a quale oggetto appartiene
		ClasseEsterna.ClasseInterna c1 = ce1.new ClasseInterna();
		c1.stampaAttEsterno();
	}

}
