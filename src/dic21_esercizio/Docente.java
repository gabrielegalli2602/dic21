package dic21_esercizio;

public class Docente extends Persona {
	
	private int annoNascita, materia;
	private static final String[] materie = {"italiano", "matematica", "geometria", "storia", "geografia", "scienze", "inglese", "arte", "musica", "educazione fisica", "religione"};
	
	public Docente(String nome, String cognome, int annoNascita, int materia) {
		super(nome, cognome);
		if (controlloAN(annoNascita)) {setAnnoNascita(annoNascita);}
		if (controlloMateria(materia)) {setMateria(materia);}
	}
	
	public Docente() {}
	
	protected boolean controlloAN(int annoNascita) {
		if (2026-annoNascita>=30 && 2026-annoNascita<=60) return true;
		return false;
	}
	
	protected void setAnnoNascita(int annoNascita) {this.annoNascita = annoNascita;}
	public int getAnnoNascita() {return annoNascita;}
	
	public boolean controlloMateria(int materia) {
		boolean esito = false;
		for (int i=0; i<materie.length; i++) {
			if (materia-1 == i) {
				esito = true;
				break;
			}
		}
		return esito;
	}
	
	public static void stampaMaterie() { 
		for (int i=0; i<materie.length; i++) {
			System.out.println((i+1)+" - " +materie[i]);
		}
	}
	
	private void setMateria(int materia) {
	
		for (int i=0; i<materie.length; i++) {
			if (materia-1 == i) {
				this.materia = i;
				break;
			}
		}
		
	}
	public int getMateria() {return materia;}
	
	@Override
	public void display() {
		System.out.println("*---------------------------------------------------------*");
		System.out.println("NOME: "+getNome());
		System.out.println("COGNOME: "+getCognome());
		System.out.println("ANNO DI NASCITA: "+getAnnoNascita());
		System.out.println("MATERIA D'INSEGNAMENTO: "+materie[getMateria()]);
		System.out.println("*---------------------------------------------------------*");
	}
}
