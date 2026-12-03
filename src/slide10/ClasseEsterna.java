package slide10;

public class ClasseEsterna {
	
	private String attEsterno;
	
	public String getAttEsterno() {
		return attEsterno;
	}
	
	public void setAttEsterno(String attEsterno) {
		this.attEsterno = attEsterno;
	}
	
	private void metodoPrivato() {
		System.out.println("Metodo privato");
	}
	
	//Definisco una classe interna per avere accesso ai datti dichirarati privati
	public class ClasseInterna{
		public void stampaAttEsterno() {
			metodoPrivato();
			System.out.println(attEsterno); //privato quindi accessibile solo qui
		}
	}

}
