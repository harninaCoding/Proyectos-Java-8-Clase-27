package control;

import modelo.Cajere;
import modelo.Cliente;
import modelo.Cola;
import objectMother.ArticuloEnStockOM;
import repositorios.ArticulosRepositorio;

public class Supermercado {
	private final ArticulosRepositorio articulosRepositorio;
	public ArticulosRepositorio getArticulosRepositorio() {
		return articulosRepositorio;
	}

	private  Cajere cajere;
	private final Cola cola;

	public Supermercado() {
		super();
		articulosRepositorio=new ArticulosRepositorio(new ArticuloEnStockOM());
		cola=new Cola();
		abrir();
	}

	private void abrir() {
		
		cajere=new Cajere("AAA", 120);
	}
	
	public Cola getCola() {
		return cola;
	}

	public void desarrollo(Cliente cliente) {
		cajere.cobrarCliente(cola.sacar());
	}
	
	
}
