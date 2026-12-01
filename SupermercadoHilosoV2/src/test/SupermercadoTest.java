package test;

import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import control.Supermercado;
import modelo.Articulo;
import modelo.Cliente;

class SupermercadoTest {

	@Test
	void test() throws InterruptedException {
		Supermercado supermercado = new Supermercado();
		// Esto es una copia de la lista
//		List<Articulo> original = List.copyOf(supermercado.getArticulosRepositorio().getLista());
		// Esto es un clon de la lista
		// Para hacer un clon
		List<Articulo> original = supermercado.getArticulosRepositorio().getLista().stream()
				.map(Articulo::new)
				.toList();
		Cliente cliente = new Cliente("AAA",supermercado.getArticulosRepositorio().getLista(),supermercado.getCola());
//		supermercado.desarrollo(cliente);
		new Thread(cliente).start();
		//Que ocurre si no esperamos?
		Thread.sleep(1);
		List<Articulo> resultante = supermercado.getArticulosRepositorio().getLista();
		Map<Articulo, Integer> cesta = cliente.getCarrito().getCesta();
		//Loq ue debe debe cumplir
		assertTrue(cesta.entrySet().stream().allMatch((entry) -> {
			Articulo articuloOriginal = original.stream().filter(art -> art.equals(entry.getKey())).findFirst().get();
			Articulo articuloResultante = resultante.stream().filter(art -> art.equals(entry.getKey())).findFirst()
					.get();
			return articuloOriginal.getStock() == articuloResultante.getStock() + entry.getValue();
		}));
		//lo que no debe cumplir porque es complementario
		assertFalse(cesta.entrySet().stream().allMatch((entry)->{
			Articulo articuloOriginal = original.stream().filter(art->art.equals(entry.getKey())).findFirst().get();
			Articulo articuloResultante = resultante.stream().filter(art->art.equals(entry.getKey())).findFirst().get();
			return articuloOriginal.getStock()==articuloResultante.getStock()+entry.getValue()+1;			
		}));
	}

}
