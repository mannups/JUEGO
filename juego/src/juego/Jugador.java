package juego;

import java.util.Random;

public class Jugador {

	//juego de moises (ps)
	
	
	String nombre;
	int vitalidad=50000;
	int ataque;
	int defensa;
	int numPociones=3;
	int xp;
	int nivel;

	
	
	Jugador() {
	}
	
	Jugador(String nombre, String cadenaAsteriscos, int vitalidad, int ataque, int defensa, int numPociones, int xp) {
		this.nombre = nombre;
		this.vitalidad = vitalidad;
		this.ataque = ataque;
		this.defensa = defensa;
		this.numPociones = numPociones;
		this.xp = xp;
	}
	final int CURACION_POCION = 200;
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getVitalidad() {
		return vitalidad;
	}
	public void setVitalidad(int vitalidad) {
		this.vitalidad = vitalidad;
	}
	public int getAtaque() {
		return ataque;
	}
	public void setAtaque(int ataque) {
		this.ataque = ataque;
	}
	public int getDefensa() {
		return defensa;
	}
	public void setDefensa(int defensa) {
		this.defensa = defensa;
	}
	public int getNumPociones() {
		return numPociones;
	}
	public void setNumPociones(int numPociones) {
		this.numPociones = numPociones;
	}
	public int getXp() {
		return xp;
	}
	public void setXp(int xp) {
		this.xp = xp;
	}
	public int getCURACION_POCION() {
		return CURACION_POCION;
	}

}
