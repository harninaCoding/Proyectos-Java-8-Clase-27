package modelo;

import java.util.HashMap;
import java.util.Map;

public class Cart {
	private final Map<Articulo, Integer> cesta;

	public Map<Articulo, Integer> getCesta() {
		return cesta;
	}

	public Cart() {
		super();
		cesta = new HashMap<>();
	}

	public void agregar(Articulo articulo, int cantidad) {
			int cantidadReal = articulo.gestionarStock(cantidad);
			if (cantidadReal>0) {
				cesta.put(articulo, cantidadReal);
//				try {
//					Thread.sleep(1);
//				} catch (InterruptedException e) {
//					// TODO Auto-generated catch block
//					e.printStackTrace();
//				}
				Waster.wasteTime(1000000, 3000000);
			}
	}
	
	public float totalizarCuenta() {
		return (float) cesta.entrySet().stream().mapToDouble(entry->{
			return entry.getKey().getPrecio()*entry.getValue();
		}).sum();
	}
}
