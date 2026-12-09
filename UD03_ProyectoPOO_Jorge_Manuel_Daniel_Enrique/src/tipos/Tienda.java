package tipos;

import java.util.ArrayList;

import java.util.Comparator;

import java.util.List;

public class Tienda {

private List<Videojuego> catalogo;

public Tienda(List<Videojuego> catalogo) {

if (catalogo.size() <= 0) {

throw new IllegalArgumentException("No hay videojuegos en el catálogo");

}

this.catalogo = new ArrayList<Videojuego>(catalogo);

}

public List<Videojuego> getCatalogo() {

return new ArrayList<Videojuego>(catalogo);

}

public void añadirVideojuego(Videojuego videojuego) {

catalogo.add(videojuego);

}

public void eliminarVideojuego(Videojuego videojuego) {

catalogo.remove(videojuego);

}

public void mostrarCatalogo() {

for (Videojuego videojuego : catalogo) {

System.out.println(videojuego.getNombre());

}

}

public List<Videojuego> videojuegosOferta() {

List<Videojuego> res = new ArrayList<Videojuego>();

for (Videojuego videojuego : catalogo) {

if (videojuego.getDescuento()) {

res.add(videojuego);

}

}

return res;

}

public Videojuego buscaVideojuego(String n) {

Videojuego ans = null;

for (Videojuego videojuego : catalogo) {

if (videojuego.getNombre().equals(n)) {

ans = videojuego;

}

}

return ans;

}

public List<Videojuego> filtraGenero(String n) {

List<Videojuego> ans = new ArrayList<Videojuego>();

for (Videojuego videojuego : catalogo) {

if (videojuego.getGenero().equals(n)) {

ans.add(videojuego);

}

}

return ans;

}

public List<Videojuego> ordenarPorPrecio() {

List<Videojuego> res = new ArrayList<>(catalogo);

res.sort(Comparator.comparing(Videojuego::getPrecio));

return res;

}

@Override

public String toString() {

return "Tienda [catalogo=" + catalogo + "]";

}

}