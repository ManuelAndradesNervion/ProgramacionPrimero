package test;

import tipos.Ludoteca;
import tipos.Videojuego;

public class TestProyecto {
	public static void main(String[] args) {
<<<<<<< HEAD
		Videojuego videojuego1 = new Videojuego("V01", "Primer Videojuego", 90, false);
		Videojuego videojuego2 = new Videojuego("V02", "Segundo Videojuego", 120, true);
		Videojuego videojuego3 = new Videojuego("V03", "Tercer Videojuego", 30, false);
		Videojuego videojuego4 = new Videojuego("V01", "Cuarto Videojuego", 180, true);

		Ludoteca ludoteca = new Ludoteca("Biblioteca Manuel");

		ludoteca.agregarVideojuego(videojuego1);
		ludoteca.agregarVideojuego(videojuego2);
		ludoteca.agregarVideojuego(videojuego3);

		System.out.println("¿Se añadió duplicado V01?: " + ludoteca.agregarVideojuego(videojuego4));
		System.out.println("Se encontró videojuego 2?: " + ludoteca.buscarVideojuego("V02"));
		System.out.println("¿Existe el código V99?: " + ludoteca.buscarVideojuego("V99"));
		System.out.println("¿Qué juegos estan pendientes?: " + ludoteca.obtenerPendientes());
		System.out.println("¿Qué videojuego es el más jugado?: " + ludoteca.masJugado());
		System.out.println("¿Cual es la cantidad de juegos de la ludoteca?: " + ludoteca.contarVideojuegos());
		videojuego1.jugar(30);
		System.out.println("Horas jugadas de V01 tras jugar 30 min: " + videojuego1.getHorasJugadas());
		System.out.println("¿Es el videojuego 1 identico al videojugo 4?: " + videojuego1.equals(videojuego4));
		System.out.println("¿Cuantas parejas de juegos suman el objetivo? " + ludoteca.contarParejas(150));
		System.out.println("¿Cuál es la mayor racha en la que el juego siguiente tiene más minutos jugados que el anterior?: " + ludoteca.mayorRachaCreciente());
		System.out.println("Número de juegos completados mediante recursividad: " + ludoteca.contarCompletadosRecursivo());
		System.out.println("Is there a number that is bigger than the previous one and the next one?: " + ludoteca.firstLocalMaximum());
	}
}
=======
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
>>>>>>> branch 'main' of https://github.com/ManuelAndradesNervion/ProgramacionPrimero.git
