package ro.emanuel.pojo;

public class Dulap {
	
	private int id;
	private int sertare;
	private String culoare;
	
	
	public Dulap(int id, int sertare, String culoare) {
		super();
		this.id = id;
		this.sertare = sertare;
		this.culoare = culoare;
	}
	
	public Dulap () {
		
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCuloare() {
		return culoare;
	}
	public void setCuloare(String culoare) {
		this.culoare = culoare;
	}
	public int getSertare() {
		return sertare;
	}
	public void setSertare(int sertare) {
		this.sertare = sertare;
	}
	
	
	

}
