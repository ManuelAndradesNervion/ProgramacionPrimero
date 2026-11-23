package ejercicios;

import java.util.List;

public class Ejercicios {

	public static Integer primeraDupliacion(List<Integer> energias) {
		Integer res = -1;
		if (energias.size() < 2) {
			res = -1;
		} else {
			for (int i = 1; i < energias.size(); i++) {
				Integer numeroActual = energias.get(i);
				Integer numeroAnterior = energias.get(i - 1);
				if (numeroActual == (numeroAnterior * 2)) {
					res = i;
					break;
				}
			}
		}
		return res;
	}

	public static Integer sumaCifras(Integer n) {
		if (n < 10) {
			return n;
		}
		return (n % 10) + sumaCifras(n / 10);
	}
}
