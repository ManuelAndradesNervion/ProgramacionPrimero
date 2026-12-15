package test;

import tipos.Ludoteca;
import tipos.Videojuego;

public class TestProyecto {
	public static void main(String[] args) {
		Videojuego V01 = new Videojuego("V01", "Juego1", 90, false);
		Videojuego V02 = new Videojuego("V02", "Juego2", 120, true);
		Videojuego V03 = new Videojuego("V03", "Juego3", 30, false);
		Videojuego V04 = new Videojuego("V01", "Juego4", 180, true);

		Ludoteca ludoteca = new Ludoteca("Biblioteca papoteMalote");
		ludoteca.agregarVideojuego(V01);
		ludoteca.agregarVideojuego(V02);
		ludoteca.agregarVideojuego(V03);
		ludoteca.agregarVideojuego(V04);

	}
}