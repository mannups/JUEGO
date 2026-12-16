package juego;

import java.util.Random;

public class Enemigo {

	
String cadenaAsteriscosEnemigo;
int vitalidad;
int ataque;
int defensa;
int probCritico;
int probCriticoBoss;
int contadorEnemigo;
int vidaAsteriscosEnemigo;

Enemigo(){
	
}

Enemigo(String cadenaAsteriscosEnemigo, int vitalidad, int ataque, int defensa, int probCritico, int probCriticoBoss,
		int contadorEnemigo, int vidaAsteriscosEnemigo) {
	this.cadenaAsteriscosEnemigo = cadenaAsteriscosEnemigo;
	this.vitalidad = vitalidad;
	this.ataque = ataque;
	this.defensa = defensa;
	this.probCritico = probCritico;
	this.probCriticoBoss = probCriticoBoss;
	this.contadorEnemigo = contadorEnemigo;
	this.vidaAsteriscosEnemigo = vidaAsteriscosEnemigo;
}

public String getCadenaAsteriscosEnemigo() {
	return cadenaAsteriscosEnemigo;
}

public void setCadenaAsteriscosEnemigo(String cadenaAsteriscosEnemigo) {
	this.cadenaAsteriscosEnemigo = cadenaAsteriscosEnemigo;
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

public int getProbCritico() {
	return probCritico;
}

public void setProbCritico(int probCritico) {
	this.probCritico = probCritico;
}

public int getProbCriticoBoss() {
	return probCriticoBoss;
}

public void setProbCriticoBoss(int probCriticoBoss) {
	this.probCriticoBoss = probCriticoBoss;
}

public int getContadorEnemigo() {
	return contadorEnemigo;
}

public void setContadorEnemigo(int contadorEnemigo) {
	this.contadorEnemigo = contadorEnemigo;
}

public int getVidaAsteriscosEnemigo() {
	return vidaAsteriscosEnemigo;
}

public void setVidaAsteriscosEnemigo(int vidaAsteriscosEnemigo) {
	this.vidaAsteriscosEnemigo = vidaAsteriscosEnemigo;
}

		}	
