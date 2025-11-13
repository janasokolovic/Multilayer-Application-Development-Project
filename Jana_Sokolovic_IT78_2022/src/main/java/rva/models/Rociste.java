package rva.models;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;


@Entity
public class Rociste implements Serializable{
	
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@SequenceGenerator(name = "Rociste_ID_GEN", sequenceName= "rociste_SEQ", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "Rociste_ID_GEN")
	private int id;
	private Date datumrocista;
	private String sudnica;
	
	@ManyToOne
	@JoinColumn(name = "ucesnik")
	 private Ucesnik ucesnik;
	
	@ManyToOne
	@JoinColumn(name = "predmet")
	 private Predmet predmet;
	
	
	
	public Rociste() {
		super();
	}
	public Rociste(int id, Date datumrocista, String sudnica) {
		super();
		this.id = id;
		this.datumrocista = datumrocista;
		this.sudnica = sudnica;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Date getDatumrocista() {
		return datumrocista;
	}
	public void setDatumrocista(Date datumrocista) {
		this.datumrocista = datumrocista;
	}
	public String getSudnica() {
		return sudnica;
	}
	public void setSudnica(String sudnica) {
		this.sudnica = sudnica;
	}
	public Ucesnik getUcesnik() {
		return ucesnik;
	}
	public void setUcesnik(Ucesnik ucesnik) {
		this.ucesnik = ucesnik;
	}
	public Predmet getPredmet() {
		return predmet;
	}
	public void setPredmet(Predmet predmet) {
		this.predmet = predmet;
	}
	
	
	
}