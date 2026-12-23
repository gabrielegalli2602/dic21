package dic21_esercizio;
import java.util.Scanner;
import java.util.ArrayList;

public class Scuola {

	public static void main(String[] args) {
		
		Scanner testi = new Scanner(System.in);
		Scanner numeri = new Scanner(System.in);
		
		ArrayList<Studente> studenti = new ArrayList<Studente>();
		ArrayList<Docente> docenti = new ArrayList<Docente>();
		ArrayList<SocioClub> sociClub = new ArrayList<SocioClub>();
		
		String nome, cognome, cognomeDoc;
		int annoNascita, progressivo = 0, annoCertificato;
		
		System.out.println("BENVENUTO NELLA SCUOLA PRIMARIA JAVITA156!");
		System.out.println();
		int scelta;
		do {
		
			System.out.println("MENU'");
			System.out.println("1) Inserisci nuovo studente.");
			System.out.println("2) Inserisci nuovo docente.");
			System.out.println("3) Inserisci un nuovo socio del club di pallavolo.");
			System.out.println("4) Visualizza la lista degli studenti.");
			System.out.println("5) Visualizza la lista dei docenti.");
			System.out.println("6) Visualizza la lista dei soci del club.");
			System.out.println("7) Chiudi il programma.");
			System.out.println();
			
			System.out.print("Inserisci l'operazione da eseguire [1 - 7]: ");
			scelta = numeri.nextInt();
			
			switch (scelta) {
				
			case 1: 
				
				progressivo++;
				if (progressivo == 1000) {
					progressivo = 1;
				}
				
				Persona persS = new Studente();
				System.out.print("Inserisci il nome dello studente [Esempio: Mario]: ");
				nome = testi.nextLine();
				System.out.print("Inserisci il cognome dello studente [Esempio: Rossi]: ");
				cognome = testi.nextLine();
				System.out.print("Inserisci l'anno di nascita dello studente [validi: 2013 - 2021]: ");
				annoNascita = numeri.nextInt();
				if (!persS.controlloAN(annoNascita)) {
					System.out.println("Età non valida per iscrivere lo studente.");
					break;
				}
				
				int classe;
				boolean errCL;
				do {
					System.out.print("Inserisci la classe dello studente [dalla 1° alla 5°]: ");
					classe = numeri.nextInt();
					switch(classe) {
					case 1,2,3,4,5:
						errCL = false;
						break;
					default:
						System.out.println("Errore di inserimento della classe.");
						errCL = true;
						break;
					}
				}while(errCL);
				
				char sezione;
				boolean errSZ;
				do {
					System.out.print("Inserisci la sezione della classe [A, B, C, D]: ");
					sezione = testi.nextLine().toUpperCase().charAt(0);
					switch(sezione) {
					case 'A','B','C','D':
						errSZ = false;
						break;
					default:
						System.out.println("Errore di inserimento della sezione.");
						errSZ = true;
						break;
					}
				}while(errSZ);
				
				do {
					System.out.print("Inserisci l'anno di rilascio del certificato medico [valido: 2024 - 2026]: ");
					annoCertificato = numeri.nextInt();
					if (2026-annoCertificato>2 || annoCertificato>2026) {
						System.out.println("Ci dispiace, ma per usufruire della palestra c'è bisogno di un certificato valido. Ritenti con un valore valido.");
					}
				}	while(2026-annoCertificato>2 || annoCertificato>2026);
				
				System.out.print("Inserisci il cognome del dottore che ha rilasciato il certificato medico: ");
				cognomeDoc = testi.nextLine();
				
				Studente studente = new Studente(nome, cognome, annoNascita, classe, sezione, progressivo, annoCertificato, cognomeDoc);
				if (!studente.controlloAN(annoNascita)) {
					System.out.println("Lo studente non è stato iscritto, poichè troppo grande/piccolo.");
					switch(progressivo) {
					case 0:
						break;
					default:
						progressivo--;
						break;
					}
				}	else if(2026-annoCertificato>2) {
						System.out.println("Il certificato medico rilasciato non è valido. Per poter accedere alla palestra, bisogna rinnovare il certificato. N.B: Il certificato non deve superare la validità massima di 2 anni!"); studenti.add(studente);
					}	else {System.out.println("Lo studente è stato iscritto con successo!"); studenti.add(studente);}
				break;
			
			case 2:
				Persona persD = new Docente();
				System.out.print("Inserisci il nome del docente [Esempio: Mario]: ");
				nome = testi.nextLine();
				System.out.print("Inserisci il cognome del docente [Esempio: Rossi]: ");
				cognome = testi.nextLine();
				System.out.print("Inserisci l'anno di nascita del docente [accettati: 1966 - 1996]: ");
				annoNascita = numeri.nextInt();
				if (!persD.controlloAN(annoNascita)) {
					System.out.println("Età non valida per insegnare.");
					break;
				}	
				
				System.out.println("MATERIE DELLA SCUOLA PRIMARIA");
				Docente.stampaMaterie();
				System.out.print("Inserisci la materia che insegna il docente: ");
				int materia = numeri.nextInt();
				
				Docente docente = new Docente(nome, cognome, annoNascita, materia);
				if(!docente.controlloMateria(materia)) {
						System.out.println("Materia sconosciuta.");
				}	else {
						System.out.println("Docente aggiunto con successo!");
						docenti.add(docente);
					}
				break;
				
			case 3:
				System.out.print("Inserisci il nome del socio del club [Esempio: Mario]: ");
				nome = testi.nextLine();
				System.out.print("Inserisci il cognome del socio del club [Esempio: Rossi]: ");
				cognome = testi.nextLine();
				do {
					System.out.print("Inserisci l'anno di rilascio del certificato medico [valido: 2024 - 2026]: ");
					annoCertificato = numeri.nextInt();
					if (2026-annoCertificato>2 || annoCertificato>2026) {
						System.out.println("Ci dispiace, ma per usufruire della palestra c'è bisogno di un certificato valido. Ritenti con un valore valido.");
					}
				}	while(2026-annoCertificato>2 || annoCertificato>2026);
				
				System.out.print("Inserisci il cognome del dottore che ha rilasciato il certificato medico: ");
				cognomeDoc = testi.nextLine();
				SocioClub socio = new SocioClub(nome, cognome, annoCertificato, cognomeDoc);
				System.out.println("Socio del club di pallavolo aggiunto con successo!");
				sociClub.add(socio);
				break;
			
			case 4:
				switch(studenti.size()) {
				case 0:
					System.out.println("LA LISTA STUDENTI E' VUOTA");
					break;
				default:
					System.out.println("LISTA STUDENTI:");
					for (Studente stud : studenti) {
						stud.display();
					}
					break;
				}
				break;
				
			case 5:
				switch(docenti.size()) {
				case 0:
					System.out.println("LA LISTA DOCENTI E' VUOTA");
					break;
				default:
					System.out.println("LISTA DOCENTI:");
					for (Docente doc : docenti) {
						doc.display();
					}
					break;
				}
				break;
			
			case 6:
				switch(sociClub.size()) {
				case 0:
					System.out.println("LA LISTA SOCI E' VUOTA");
					break;
				default:
					System.out.println("LISTA SOCI CLUB:");
					for (SocioClub soc : sociClub) {
						soc.display();
					}
					break;
				}
				break;
				
			case 7:
				System.out.println("Programma terminato.");
				break;
	
			default:
				System.out.println("Scelta inserita non valida. Si prega di ritentare.");
				break;
			}
			
			System.out.println();
			
		} while(scelta!=7);
		
		testi.close();
		numeri.close();
		System.exit(0);

	}

}
