package test;

import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import org.junit.jupiter.api.Test;

import control.Supermercado;
import modelo.Articulo;
import modelo.Cliente;

class SupermercadoTest {

	@Test
	void test() throws InterruptedException, ExecutionException {
		Supermercado supermercado = new Supermercado();
		// Esto es una copia de la lista
//		List<Articulo> original = List.copyOf(supermercado.getArticulosRepositorio().getLista());
		// Esto es un clon de la lista
		// Para hacer un clon
		List<Articulo> original = supermercado.getArticulosRepositorio().getLista().stream()
				.map(Articulo::new)
				.toList();
		Cliente cliente = new Cliente("AAA",supermercado.getArticulosRepositorio().getLista(),supermercado.getCola());
		ExecutorService newCachedThreadPool = Executors.newCachedThreadPool();
		Future<Cliente> futuro = newCachedThreadPool.submit(cliente);
		//get bloquea el hilo principal hasta que Future llega
		Cliente cliente2 = futuro.get();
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
		assertFalse(cesta.entrySet().stream().allMatch((entry)->{
			Articulo articuloOriginal = original.stream().filter(art->art.equals(entry.getKey())).findFirst().get();
			Articulo articuloResultante = resultante.stream().filter(art->art.equals(entry.getKey())).findFirst().get();
			return articuloOriginal.getStock()==articuloResultante.getStock()+entry.getValue()-1;			
		}));
	}

}
