package test;

import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;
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
		HashMap<Articulo, Integer> comprado=new HashMap<Articulo, Integer>();
		ExecutorService newCachedThreadPool = Executors.newCachedThreadPool();
		Cliente cliente = new Cliente("AAA",supermercado.getArticulosRepositorio().getLista(),supermercado.getCola());
		Future<Cliente> futuro = newCachedThreadPool.submit(cliente);
		//get bloquea el hilo principal hasta que Future llega
		Cliente cliente2 = futuro.get();
		Map<Articulo, Integer> cesta = cliente2.getCarrito().getCesta();
		cesta.forEach((articulo,cantidad)->{
			comprado.merge(articulo, cantidad, Integer::sum);
		});
//		///////////////////////////////////// varios clientes
		 cliente = new Cliente("AAA",supermercado.getArticulosRepositorio().getLista(),supermercado.getCola());
		 futuro = newCachedThreadPool.submit(cliente);
		//get bloquea el hilo principal hasta que Future llega
		cliente2 = futuro.get();
		cesta = cliente2.getCarrito().getCesta();
		cesta.forEach((articulo,cantidad)->{
			comprado.merge(articulo, cantidad, Integer::sum);
		});
		/////////////////////////////
		List<Articulo> resultante = supermercado.getArticulosRepositorio().getLista();
		
		//Loq ue debe debe cumplir
		assertTrue(comprado.entrySet().stream().allMatch((entry) -> {
			Articulo articuloOriginal = original.stream().filter(art -> art.equals(entry.getKey())).findFirst().get();
			Articulo articuloResultante = resultante.stream().filter(art -> art.equals(entry.getKey())).findFirst()
					.get();
			return articuloOriginal.getStock() == articuloResultante.getStock() + entry.getValue();
		}));
		//lo que no debe cumplir porque es complementario
		assertFalse(comprado.entrySet().stream().allMatch((entry)->{
			Articulo articuloOriginal = original.stream().filter(art->art.equals(entry.getKey())).findFirst().get();
			Articulo articuloResultante = resultante.stream().filter(art->art.equals(entry.getKey())).findFirst().get();
			return articuloOriginal.getStock()==articuloResultante.getStock()+entry.getValue()+1;			
		}));
		assertFalse(comprado.entrySet().stream().allMatch((entry)->{
			Articulo articuloOriginal = original.stream().filter(art->art.equals(entry.getKey())).findFirst().get();
			Articulo articuloResultante = resultante.stream().filter(art->art.equals(entry.getKey())).findFirst().get();
			return articuloOriginal.getStock()==articuloResultante.getStock()+entry.getValue()-1;			
		}));
	}

}
