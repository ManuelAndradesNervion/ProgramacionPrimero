package ejercicios;

import java.util.List;

public class Ejercicios {
	public static Integer motoresRevisados(List<Integer> vibraciones, Integer limite) {
		Integer res = 0;
		Integer i = 0;

		if (vibraciones.isEmpty()) {
			res = 0;
		} else {
			while (i < vibraciones.size()) {
				if (vibraciones.get(i) < limite) {
					res++;
				} else if (vibraciones.get(i) <= limite) {
					break;
				}
				i++;
			}
		}
		return res;
	}

	public static void dibujarX(Integer lado) {
		for (int i = 0; i < lado; i++) {
			for (int j = 0; j < lado; j++) {
				if (i == j || i + j == lado - 1) {
					System.out.print("*");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
}
