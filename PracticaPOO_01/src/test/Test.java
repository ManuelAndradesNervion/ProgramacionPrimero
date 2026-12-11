package test;

import tipos.Coche;
import tipos.Taller;

public class Test {

	public static void main(String[] args) {

		System.out.println("=== 1. PRUEBAS DE VALIDACIÓN EN COCHE ===");
		try {
			Coche cocheInvalido = new Coche("", "Seat Ibiza", 50000, 200.0, "Frenos");
			System.out.println("ERROR: No debería haber creado " + cocheInvalido);
		} catch (IllegalArgumentException e) {
			System.out.println("OK matrícula vacía capturada: " + e.getMessage());
		}

		try {
			Coche cocheKmNegativos = new Coche("1111AAA", "Ford Focus", -100, 150.0, "Aceite");
			System.out.println("ERROR: No debería haber creado " + cocheKmNegativos);
		} catch (IllegalArgumentException e) {
			System.out.println("OK kilómetros negativos capturados: " + e.getMessage());
		}

		System.out.println("\n=== 2. CREACIÓN DE COCHES Y MÉTODOS PROPIOS ===");
		Coche c1 = new Coche("1234ABC", "Toyota Corolla", 19200, 120.0, "Revisión");
		Coche c2 = new Coche("5678DEF", "Seat León", 115000, 450.0, "Embrague");
		Coche c3 = new Coche("9012GHI", "BMW Serie 3", 210000, 200.0, "Motor");
		Coche c4 = new Coche("3456JKL", "Renault Clio", 59500, 600.0, "Caja cambios");

		System.out.println("C1 original: " + c1);
		System.out.println("Precio C1 con IVA: " + c1.calcularPrecioConIva());
		c1.aplicarDescuento(10.0);
		System.out.println("Coste C1 tras 10% descuento: " + c1.getCosteReparacion());

		try {
			c1.aplicarDescuento(150.0);
		} catch (IllegalArgumentException e) {
			System.out.println("OK descuento > 100 capturado: " + e.getMessage());
		}

		System.out.println("\n=== 3. CREACIÓN Y GESTIÓN DE TALLER ===");
		try {
			Taller tallerInvalido = new Taller("   ");
			System.out.println("ERROR: " + tallerInvalido);
		} catch (IllegalArgumentException e) {
			System.out.println("OK nombre de taller vacío capturado: " + e.getMessage());
		}

		Taller taller = new Taller("Taller MotorSur");
		taller.agregarCoche(c1);
		taller.agregarCoche(c2);
		taller.agregarCoche(c3);
		taller.agregarCoche(c4);
		System.out.println("Taller inicial: " + taller);

		try {
			Coche duplicado = new Coche("1234ABC", "Otro Modelo", 1000, 50.0, "Luces");
			taller.agregarCoche(duplicado);
		} catch (IllegalArgumentException e) {
			System.out.println("OK coche con matrícula duplicada capturado: " + e.getMessage());
		}

		System.out.println("\n=== 4. PRUEBAS DE LOS 7 MÉTODOS DEL PUNTO 12.5 ===");

		// 1. clasificarMantenimiento
		System.out.println("Clasificación 1234ABC (esperado NORMAL): " + taller.clasificarMantenimiento("1234ABC"));
		System.out.println("Clasificación 5678DEF (esperado REVISION): " + taller.clasificarMantenimiento("5678DEF"));
		System.out.println("Clasificación 9012GHI (esperado URGENTE): " + taller.clasificarMantenimiento("9012GHI"));
		System.out.println("Clasificación 0000ZZZ (esperado No encontrado.): " + taller.clasificarMantenimiento("0000ZZZ"));

		// 2. imprimirGraficoCostes
		System.out.println("\nGráfico de costes (1 * por cada 50 €):");
		taller.imprimirGraficoCostes(50);

		// 3. primeroPendienteRevision
		System.out.println("\nPrimero pendiente revisión (20000, 1000): " + taller.primeroPendienteRevision(20000, 1000));
		System.out.println("Primero pendiente revisión (20000, 100 -> null): " + taller.primeroPendienteRevision(20000, 100));

		// 4. getCosteTotalRecursivo (108.0 + 450.0 + 200.0 + 600.0 = 1358.0)
		System.out.println("\nCoste total recursivo: " + taller.getCosteTotalRecursivo());

		// 5. esCosteCasiCreciente (108 -> 450 -> 200 -> 600 -> true)
		System.out.println("¿Es coste casi creciente? (esperado true): " + taller.esCosteCasiCreciente());

		// 6. primeraVentanaObjetivo (c2 + c3 = 650.0 -> índice 1)
		System.out.println("Primera ventana de 2 con objetivo 650 (esperado 1): " + taller.primeraVentanaObjetivo(2, 650.0));
		System.out.println("Primera ventana de 2 con objetivo 2000 (esperado -1): " + taller.primeraVentanaObjetivo(2, 2000.0));

		// 7. alternatesRepairCost
		System.out.println("¿Alterna coste con umbral 300? (esperado true): " + taller.alternatesRepairCost(300.0));
		System.out.println("¿Alterna coste con umbral 500? (esperado false): " + taller.alternatesRepairCost(500.0));

		System.out.println("\n=== 5. ELIMINAR COCHE ===");
		System.out.println("Eliminar 5678DEF: " + taller.eliminarCoche("5678DEF"));
		System.out.println("Eliminar 5678DEF otra vez: " + taller.eliminarCoche("5678DEF"));
		System.out.println("Taller tras eliminar: " + taller);
	}
}