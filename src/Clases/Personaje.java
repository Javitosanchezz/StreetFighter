package Clases;

public class Personaje {
	
	private String nombre, nacionalidad, descripcion;
	private int edad, peso, potencia, velocidad, fisico;
	private double estatura;
	
	public Personaje(String nombre, String nacionalidad, int edad, double estatura, int peso, int potencia, int velocidad, int fisico, String descripcion) {
		
		this.nombre = nombre;
		this.nacionalidad = nacionalidad;
		this.edad = edad;
		this.estatura = estatura;
		this.peso = peso;
		this.potencia = potencia;
		this.velocidad = velocidad;
		this.fisico = fisico;
		this.descripcion = descripcion;
		
		
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getNacionalidad() {
		return nacionalidad;
	}

	public void setNacionalidad(String nacionalidad) {
		this.nacionalidad = nacionalidad;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public int getPeso() {
		return peso;
	}

	public void setPeso(int peso) {
		this.peso = peso;
	}

	public int getPotencia() {
		return potencia;
	}

	public void setPotencia(int potencia) {
		this.potencia = potencia;
	}

	public int getVelocidad() {
		return velocidad;
	}

	public void setVelocidad(int velocidad) {
		this.velocidad = velocidad;
	}

	public int getFisico() {
		return fisico;
	}

	public void setFisico(int fisico) {
		this.fisico = fisico;
	}

	public double getEstatura() {
		return estatura;
	}

	public void setEstatura(double estatura) {
		this.estatura = estatura;
	}

	@Override
	public String toString() {
		return nombre;
	}
	
	
	
	

}
