package enumerazione;

//ENUM -> struttura dati con un numero fisso di istanze
//le costanti devono essere la prima ria del codice
//l'ordine in cui le scriviamo determina la posizione
public enum Bevanda implements InterfaceConsumazione {
//commento github
	// implicitamente public static final
	ACQUA("Levissima", "fredda"), CAFFE("caldo"), TE, SUCCO {
		
		// classe anonim quindi senza nome, che estende in automatico enum
		// solo per la specifica costante SUCCO sovrascrive il metodo
		// consuma()
		@Override
		public void consuma() {
			System.out.println("Bevanda non più disponibile");
		}
	},
	COCA_COLA, VINO("freddo");

	String marca;
	String temperatura;
	int contatore;
	static int totale;

	// Il costruttore è implicitamente privato, non si possono creare nuove istanze
	// dall'esterno, l'insieme di costanti è chiuso
	Bevanda() {

	}

	Bevanda(String temperatura) {
		this.temperatura = temperatura;
	}

	Bevanda(String marca, String temperatura) {
		this.marca = marca;
		this.temperatura = temperatura;
	}

	public void consuma() {
		System.out.println("Sta consumando " + this.name());
		totale++;
		switch (this) {
		case ACQUA:
			this.contatore++;
			break;
		case CAFFE:
			this.contatore++;
			break;
		case TE:
			this.contatore++;
			break;
		case SUCCO:
			this.contatore++;
			break;
		case COCA_COLA:
			this.contatore++;
			break;
		case VINO:
			this.contatore++;
			break;
		default:
			System.out.println("Bevanda non riconosciuta");
		}
		System.out.println(this.contatore);
	}

	@Override
	public void servi(Bevanda b) {
		System.out.println("Sto servendo " + b);

	}

}
