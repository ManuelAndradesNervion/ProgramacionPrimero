package test;

import java.util.List;

import ejercicios.Ejercicios;

public class Test {
	public static void main(String[] args) {
		System.out.println("- Ejercicio 2 -");
		System.out.println(Ejercicios.motoresRevisados(List.of(3, 5, 9, 4), 8));
		System.out.println(Ejercicios.motoresRevisados(List.of(1, 2, 3), 10));
		System.out.println(Ejercicios.motoresRevisados(List.of(), 5));
		
		System.out.println("- Ejercicios 3 -");
		Ejercicios.dibujarX(5);
	}
}
