package cellulare;

import java.util.Scanner; //scanner non si trova in Java.lang quindi bisogna fare l'import

public class CellulareTest {
	private static Scanner scanner = new Scanner(System.in);
	private static Cellulare cellulare = new Cellulare();

	
	public static void main(String[] args) {
		
		int scelta;
        do {
            scelta = menu();
            switch (scelta) {
                case 1:
                    cellulare.ricarica();
                    break;
                case 2:
                    cellulare.impostaTariffa();
                    break;
                case 3:
                	cellulare.chiama();
                    break;
                case 4:
                	cellulare.credito();
                    break;
                case 5:
                	cellulare.contatoreChiamate();
                    break;
                case 6:
                	cellulare.azzeraChiamate();
                    break;
                case 7:
                	cellulare.spegni();
                    break;
                default : System.out.println("\nInserisci un numero valido.");
                
            }
		

	}while (scelta != 7);
	}
	
        
        public static int menu() {
            System.out.println("\n=== MIO CELLULARE ===");
            System.out.println("1: Ricarica");
            System.out.println("2: Imposta tariffa");
            System.out.println("3: Chiama");
            System.out.println("4: Credito");
            System.out.println("5: Contatore Chiamate");
            System.out.println("6: Azzera chiamate");
            System.out.println("7: Spegni");
            System.out.print("Seleziona un'opzione: ");
            
            while (!scanner.hasNextInt()) {
                System.out.print("Per favore, inserisci un numero valido: ");
                scanner.next();
            }
            int scelta = scanner.nextInt();
            scanner.nextLine();
            return scelta;
        
	}
	
}

