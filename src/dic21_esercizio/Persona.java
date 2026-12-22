package dic21_esercizio;

public abstract class Persona {
	
	private String nome, cognome;
	private int annoNascita;
	
	public Persona(String nome, String cognome, int annoNascita) {
		setNome(nome);
		setCognome(cognome);
		if (controlloAN(annoNascita)) {setAnnoNascita(annoNascita);}
	}
	
	public Persona() {}
	
	private void setNome(String nome) {this.nome = nome;}
	public String getNome() {return nome;}
	
	private void setCognome(String cognome) {this.cognome = cognome;}
	public String getCognome() {return cognome;}
	
	protected abstract boolean controlloAN(int annoNascita);
	
	private void setAnnoNascita(int annoNascita) {this.annoNascita = annoNascita;}
	public int getAnnoNascita() {return annoNascita;}
	
	public void display() {
		System.out.println(getNome()+" "+getCognome()+" "+getAnnoNascita());
	}
	
	

}
