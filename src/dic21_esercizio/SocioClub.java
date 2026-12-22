package dic21_esercizio;

public class SocioClub implements Certificato{
	
	private String nome, cognome, cognomeDoc;
	private int annoCertificato;
	
	public SocioClub(String nome, String cognome, int annoCertificato, String cognomeDoc) {
		setNome(nome);
		setCognome(cognome);
		setAnnoCertificato(annoCertificato);
		setMedico(cognomeDoc);
	}
	
	private void setNome(String nome) {this.nome = nome;}
	public String getNome() {return nome;}
	
	private void setCognome(String cognome) {this.cognome = cognome;}
	public String getCognome() {return cognome;}
	
	public void setAnnoCertificato (int annoCertificato) {this.annoCertificato = annoCertificato;}
	public int getAnnoCertificato() {return annoCertificato;};
	public void setMedico(String cognomeDoc) {this.cognomeDoc = cognomeDoc;}
	public String getMedico() {return cognomeDoc;}
	
	public void display() {
		System.out.println(getNome()+" "+getCognome()+" "+getAnnoCertificato()+" "+getMedico());
	}

}
