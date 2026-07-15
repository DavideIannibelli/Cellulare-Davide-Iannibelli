package cellulare;

import java.util.Scanner; //scanner non si trova in Java.lang quindi bisogna fare l'import

public class Cellulare {
	private Scanner scanner = new Scanner(System.in);
	private double creditoDisponibile = 0.0;
	private int chiamateEffettuate;
	private double tariffa;

	public void ricarica() {
		System.out.println("Seleziona l'importo da ricaricare tra le opzioni: 5.0€, 10.0€ , 25.0€ ");
		int importoRicarica = scanner.nextInt();
		if(scanner.hasNextLine()) scanner.nextLine();
		creditoDisponibile += importoRicarica;
		System.out.println("SMS: Grazie per aver effettuato la ricarica di " + importoRicarica + " €");
		System.out.println("Il tuo credito disponibile è pari a  " + creditoDisponibile + " €");

	}

	private int menuImpostaTariffa() {

		System.out.println("Seleziona l'opzione di tariffa desiderata: ");

		System.out.println("10- 0.10 cent al minuto ");
		System.out.println("50- 0.50 cent al minuto ");
		System.out.println("100- 1.0 euro al minuto ");
		int scelta = scanner.nextInt();
		if(scanner.hasNextLine()) scanner.nextLine();
		return scelta;

	}

	public void impostaTariffa() {

		do {
			tariffa = menuImpostaTariffa();
			if (tariffa != 10 && tariffa != 50 && tariffa != 100) {
				System.out.println(tariffa + " NON E' UNA DELLE OPZIONI DISPONIBILI!");
			}
		} while (tariffa != 10 && tariffa != 50 && tariffa != 100);

		System.out.println("Perfetto hai selezionato la tariffa " + tariffa);

		if (tariffa == 10) {
			tariffa = 0.10;
			System.out.println("Pagherai " + tariffa + "cent al minuto");
		} else if (tariffa == 50) {
			tariffa = 0.50;
			System.out.println("Pagherai " + tariffa + "cent al minuto");
		} else {
			tariffa = 1.00;
			System.out.println("Pagherai " + tariffa + "euro al minuto");
		}

	}

	public void chiama() {
		System.out.println("Componi il numero che vuoi chiamare: ");
		String numero = scanner.nextLine();
		String inizialeNumero = numero.substring(0, 1);
		if (inizialeNumero.equals("3") || inizialeNumero.equals("0")) {
			System.out.println("Verifico credito....");
		} else {
			System.out.println("Il numero è errato, deve iniziare con 3 o con 0");
			return;
		}

		System.out.println("Quanti minuti vuoi che duri la chiamata?");
		int minuti = scanner.nextInt();
		if(scanner.hasNextLine()) scanner.nextLine();
		if (minuti <= 0) {
			System.out.println("Errore: i minuti devono essere > di 0");
			return;
		}

		if (tariffa == 0) {
			System.out.println("Errore: Devi impostare prima una tariffa!");
			return;
		}

		else if (creditoDisponibile <= 0) {
			System.out.println("Credito insufficiente! Ricarica il credito.");
			return;
		}

		System.out.println("Sto chiamando il numero " + numero + "...");
		chiamateEffettuate++;
		double costoChiamata = minuti * tariffa;
		if (costoChiamata <= creditoDisponibile) {
			creditoDisponibile = creditoDisponibile - costoChiamata;
			System.out.println("La chiamata è durata " + minuti + " minuti e il credito residuo è di " + creditoDisponibile);
		} else {
			int minutiDisponibili = (int) (creditoDisponibile / tariffa);
			creditoDisponibile = 0;
			System.out.println("La chiamata è durata " + minutiDisponibili + " minuti e il credito si è azzerato ed è pari a " + creditoDisponibile);
			System.out.println("Chiamata terminata per esarimento credito!");

		}
		
		

	}

	public void credito() {
		System.out.println("Il tuo credito disponibile è di "+ creditoDisponibile);

	}

	public void contatoreChiamate() {
		System.out.println("Hai effettuato "+ chiamateEffettuate + " chiamate");		

	}

	public void azzeraChiamate() {
		chiamateEffettuate=0;
		contatoreChiamate();

	}

	public void spegni() {
		System.out.println("MIO CELLULARE Spento - ARRIVEDERCI =)");

	}

}