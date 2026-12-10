package test;

import java.util.ArrayList;
import java.util.List;

import tipos.Coche;
import tipos.Taller;

public class Test {
	public static void main(String[] args) {
		Coche c = new Coche("28173", "Bogdan", 987, 98.10, "Cancer");
		Coche c1 = new Coche("76454", "Sasa", 987, 98.10, "Leucemia");
		Coche c2 = new Coche("97453", "Manolo", 987, 98.10, "Motor");
		Coche c3 = new Coche("23534", "Jorge", 987, 98.10, "Pitoraro");
		Coche c4 = new Coche("213123", "Adam", 987, 98.10, "Metastasis");
		List<Coche> coxes = new ArrayList<Coche>();
		coxes.add(c);
		coxes.add(c1);
		coxes.add(c2);
		coxes.add(c3);
		coxes.add(c4);

		Taller t = new Taller("Paco");
	}
}
