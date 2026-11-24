package test;

import java.util.List;

import ejercicios.Ejercicios;

public class Test {
	public static void main(String[] args) {
		System.out.println("-- Ejercicio 1 --");
		System.out.println(Ejercicios.primeraDupliacion(List.of(5, 7, 9, 18)));
		System.out.println(Ejercicios.primeraDupliacion(List.of(2, 3, 4)));
		System.out.println(Ejercicios.primeraDupliacion(List.of(10)));
		System.out.println(Ejercicios.primeraDupliacion(List.of(5, 10, 20)));

		System.out.println("-- Ejercicio 2 --");
		System.out.println(Ejercicios.sumaCifras(0));
		System.out.println(Ejercicios.sumaCifras(7));
		System.out.println(Ejercicios.sumaCifras(48));
		System.out.println(Ejercicios.sumaCifras(153));

	}
}
