package eser10dic_cellulare;
import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Cellulare cellulare = new Cellulare();
		int scelta;	
		do {
		    System.out.println("===== MENU CELLULARE =====");
		    System.out.println("1. Ricarica");
		    System.out.println("2. Imposta tariffa");
		    System.out.println("3. Chiama");
		    System.out.println("4. Credito");
		    System.out.println("5. Contatore chiamate");
		    System.out.println("6. Azzera chiamate");
		    System.out.println("7. Spegni");
		    System.out.print("Scegli un'opzione: ");

		    scelta = scanner.nextInt();

		    switch (scelta) {
		    case 1:
		        System.out.print("Inserisci importo (5, 10 o 25): ");
		        double importo = scanner.nextDouble();
		        cellulare.ricarica(importo);
		        break;
		        
		    case 2:
		        System.out.print("Inserisci tariffa in centesimi al minuto: ");
		        double tariffa = scanner.nextDouble();
		        cellulare.impostaTariffa(tariffa);
		        break;
		        
		    case 3:
		        if (cellulare.controllaCreditoETariffa()) {

		            System.out.print("Inserisci numero da chiamare: ");
		            String numero = scanner.next();

		            System.out.print("Inserisci durata in minuti: ");
		            int minuti = scanner.nextInt();

		            cellulare.chiama(numero, minuti);

		        } else {
		            System.out.println("Credito o tariffa non disponibili!");
		        }
		        break;
		        
		    case 4:
		        cellulare.visualizzaCredito();
		        break;
		        
		    case 5:
		        cellulare.visualizzaChiamate();
		        break;
		        
		    case 6:
		        cellulare.azzeraChiamate();
		        break;
		        
		    case 7:
		        System.out.println("Cellulare spento. Arrivederci!");
		        break;
		        
		    default:
		        System.out.println("Scelta non valida!");
		        break;
		    }

		} while (scelta != 7);
		System.exit(0);
		
	}

}
