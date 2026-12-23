package dic21_esercizio;

public class Studente extends Persona implements Certificato {
	
	private int annoNascita, classe, annoCertificato;
	private char sezione;
	private String matricola, cognomeDoc;

	public Studente(String nome, String cognome, int annoNascita, int classe, char sezione, int progressivo, int annoCertificato, String cognomeDoc) {
		
		super(nome, cognome);
		if (controlloAN(annoNascita)) {setAnnoNascita(annoNascita);}
		setClasse(classe);
		setSezione(sezione);
		setMatricola(annoNascita, sezione, progressivo);
		setAnnoCertificato(annoCertificato);
		setMedico(cognomeDoc);
		
	}
	
	public Studente() {}
	
	protected boolean controlloAN(int annoNascita) {if (2026-annoNascita>=5 && 2026-annoNascita<=13) return true; return false;}
	
	protected void setAnnoNascita(int annoNascita) {this.annoNascita = annoNascita;}
	public int getAnnoNascita() {return annoNascita;}
	
	private void setClasse(int classe) {this.classe = classe;}
	public int getClasse() {return classe;}
	
	private void setSezione(char sezione) {this.sezione = sezione;}
	public char getSezione() {return sezione;}
	
	private void setMatricola(int annoNascita, char sezione, int progressivo) {
		String numero = "" + progressivo;
		if (progressivo < 100) {numero = "0" + numero;}
		if (progressivo < 10) {numero = "0" + numero;}
		this.matricola = (annoNascita - 2000) + numero + sezione;
	}
	public String getMatricola() {return matricola;}
	
	public void setAnnoCertificato (int annoCertificato) {this.annoCertificato = annoCertificato;}
	public int getAnnoCertificato() {return annoCertificato;};
	public void setMedico(String cognomeDoc) {this.cognomeDoc = cognomeDoc;}
	public String getMedico() {return cognomeDoc;}
	
	@Override
	public void display() {
		System.out.println("*---------------------------------------------------------*");
		System.out.println("MATRICOLA: "+getMatricola());
		System.out.println("NOME: "+getNome());
		System.out.println("COGNOME: "+getCognome());
		System.out.println("ANNO DI NASCITA: "+getAnnoNascita());
		System.out.println("CLASSE: "+getClasse());
		System.out.println("SEZIONE: "+getSezione());
		System.out.println("ANNO RILASCIO CERTIFICATO MEDICO: "+getAnnoCertificato());
		System.out.println("COGNOME MEDICO: "+getMedico());
		System.out.println("*---------------------------------------------------------*");
	}
}
