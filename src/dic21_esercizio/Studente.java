package dic21_esercizio;

public class Studente extends Persona implements Certificato {
	
	private int classe, annoCertificato;
	private char sezione;
	private String matricola, cognomeDoc;

	public Studente(String nome, String cognome, int annoNascita, int classe, char sezione, int progressivo, int annoCertificato, String cognomeDoc) {
		
		super(nome, cognome, annoNascita);
		setClasse(classe);
		setSezione(sezione);
		setMatricola(annoNascita, sezione, progressivo);
		setAnnoCertificato(annoCertificato);
		setMedico(cognomeDoc);
		
	}
	
	public Studente() {}
	
	protected boolean controlloAN(int annoNascita) {if (2026-annoNascita>=5 && 2026-annoNascita<=13) return true; return false;}
	
	private void setClasse(int classe) {this.classe = classe;}
	public int getClasse() {return classe;}
	
	private void setSezione(char sezione) {this.sezione = sezione;}
	public char getSezione() {return sezione;}
	
	private void setMatricola(int annoNascita, char sezione, int progressivo) {
		String numero = "" + progressivo; // trasformo il numero in testo
		if (progressivo < 100) {numero = "0" + numero;} // 88 -> 088
		if (progressivo < 10) {numero = "0" + numero;} // 7 -> 007
		this.matricola = (annoNascita - 2000) + numero + sezione; // 2018 -> 18, quindi 18088B
	}
	public String getMatricola() {return matricola;}
	
	public void setAnnoCertificato (int annoCertificato) {this.annoCertificato = annoCertificato;}
	public int getAnnoCertificato() {return annoCertificato;};
	public void setMedico(String cognomeDoc) {this.cognomeDoc = cognomeDoc;}
	public String getMedico() {return cognomeDoc;}
	
	@Override
	public void display() {
		System.out.println(getMatricola()+" "+getNome()+" "+getCognome()+" "+getAnnoNascita()+" "+getClasse()+"° "+getSezione());
	}
}
