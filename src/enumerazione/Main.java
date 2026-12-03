package enumerazione;

//import static -> importa i membri statici in modo da poterli utilizzare direttamente
import static enumerazione.Bevanda.*;

public class Main {
	
	public static void main(String[] args) {
		
		//NomeEnumerazione.nomeElemento
		System.out.println(Bevanda.ACQUA);
		//name() -> restituisce il nome della costante, come lo abbiamo dichirato
		System.out.println(Bevanda.ACQUA.name());
		//con import static non serve più il nome dell'enumerazione
		//ordinal() -> restituisce la posizione della costante (si parte da zero)
		System.out.println(ACQUA.ordinal());
		System.out.println(COCA_COLA.ordinal());
		
		System.out.println("------------------------");
		ACQUA.consuma();
		ACQUA.consuma();
		ACQUA.consuma();
		ACQUA.consuma();
		TE.consuma();
		//values() -> restituisce un array contenente tutte le costanti
		for(Bevanda b : Bevanda.values()) {
			System.out.println(b + " si trova in posizione " + b.ordinal());
			b.consuma();
		}
		System.out.println("Totale bevande " + Bevanda.totale);
		
	}

}
