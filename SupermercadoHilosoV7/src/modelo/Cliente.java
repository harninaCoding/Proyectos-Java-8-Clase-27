package modelo;

import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

import objectMother.ClienteListaCompra;

public class Cliente implements Callable<Cliente>{
	private final String creditCard;
	private Cart carrito;
	private Map<Articulo, Integer> listaCompra;
	private List<Articulo> folleto;
	private Cola cola;
	
	public Cliente(String creditCard, List<Articulo> folleto,Cola cola) {
		super();
		this.creditCard = creditCard;
		this.folleto = folleto;
		this.cola=cola;
	}

	public void iniciarCompra() {
		this.carrito=new Cart();
		listaCompra=new ClienteListaCompra().getListaCompra(folleto);
	}
	
	public void hacerCompra() {
		listaCompra.entrySet().stream().forEach(entry->{
			agregarCarrito(entry.getKey(), entry.getValue());
		});
	}
	
	public void hacerCola() {
		cola.ingresarEnCola(this);
	}
	
	public Cart getCarrito() {
		return carrito;
	}

	public void agregarCarrito(Articulo articulo,int cantidad) {
		synchronized (articulo) {
			carrito.agregar(articulo,cantidad);
		}
	}

	private String getCreditCard() {
		return creditCard;
	}
	
	public boolean pagarCompra(float totalizarCuenta) {
		return true;
	}

	

	@Override
	public Cliente call() throws Exception {
		iniciarCompra();
		hacerCompra();
		hacerCola();
		return this;
	}
}
