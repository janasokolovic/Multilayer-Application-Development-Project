package rva.models;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;


@Entity
public class Predmet implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@SequenceGenerator(name = "Predmet_ID_GEN", sequenceName= "predmet_SEQ", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "Predmet_ID_GEN")
	private int id;
	 private String brojpr;
	 private String opis;
	 private Date datum_pocetka;
	 private boolean aktivan;
	 
	 @ManyToOne
	 @JoinColumn(name = "sud")
	 private Sud sud;
	 
	 @OneToMany(mappedBy= "predmet")
	 @JsonIgnore
		private List<Rociste> rocista;
	 
	 
	 
	 
	 public Predmet() {
		
	}
	 public Predmet(int id, String brojpr, Date datum, boolean aktivan, String opis) {
		super();
		this.id = id;
		this.brojpr = brojpr;
		this.opis = opis;
		this.datum_pocetka = datum;
		this.aktivan = aktivan;
		
	}
	 public int getId() {
		 return id;
	 }
	 public void setId(int id) {
		 this.id = id;
	 }
	 public String getBrojpr() {
		 return brojpr;
	 }
	 public void setBrojpr(String brojpr) {
		 this.brojpr = brojpr;
	 }
	 public Date getDatum() {
		 return datum_pocetka;
	 }
	 public void setDatum(Date datum) {
		 this.datum_pocetka = datum;
	 }
	 public boolean isAktivan() {
		 return aktivan;
	 }
	 public void setAktivan(boolean aktivan) {
		 this.aktivan = aktivan;
	 }
	 public String getOpis() {
		 return opis;
	 }
	 public void setOpis(String opis) {
		 this.opis = opis;
	 }
	 public Sud getSud() {
		 return sud;
	 }
	 public void setSud(Sud sud) {
		 this.sud = sud;
	 }
	 public List<Rociste> getRocista() {
		 return rocista;
	 }
	 public void setRocista(List<Rociste> rocista) {
		 this.rocista = rocista;
	 }
	 
	 

}