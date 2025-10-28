package com.coderhouse.dao;

import java.util.List;

import org.springframework.stereotype.Service;

import com.coderhouse.models.Categoria;
import com.coderhouse.models.Cliente;
import com.coderhouse.models.DetalleFactura;
import com.coderhouse.models.Factura;
import com.coderhouse.models.Producto;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@Service
public class DaoFactory {
	
	@PersistenceContext
	private EntityManager em;
	

	
	@Transactional
	public void persistirCliente(Cliente cliente) {
		em.persist(cliente);
	}
	
	@Transactional
	public void persistirProducto(Producto producto) {
		em.persist(producto);
	}
	
	@Transactional
	public void persistirCategoria(Categoria categoria) {
		em.persist(categoria);
	}
	
	@Transactional
	public void persistirFactura(Factura factura) {
		em.persist(factura);
	}
	

	
	@Transactional
	public Cliente getClienteById(Long clienteId) throws Exception {
		try {
			TypedQuery<Cliente> query = em.createQuery("SELECT c FROM Cliente c WHERE c.id = :id", Cliente.class);
			return query.setParameter("id", clienteId).getSingleResult();
		} catch (Exception err) {
			throw new Exception("El cliente no existe!");
		}
	}
	
	@Transactional
	public Producto getProductoById(Long productoId) throws Exception {
		try {
			TypedQuery<Producto> query = em.createQuery("SELECT p FROM Producto p WHERE p.id = :id", Producto.class);
			return query.setParameter("id", productoId).getSingleResult();
		} catch (Exception err) {
			throw new Exception("El producto no existe!");
		}
	}
	
	@Transactional
	public Categoria getCategoriaById(Long categoriaId) throws Exception {
		try {
			TypedQuery<Categoria> query = em.createQuery("SELECT c FROM Categoria c WHERE c.id = :id", Categoria.class);
			return query.setParameter("id", categoriaId).getSingleResult();
		} catch (Exception err) {
			throw new Exception("La categoria no existe!");
		}
	}
	
	@Transactional
	public Factura getFacturaById(Long facturaId) throws Exception {
		try {
			TypedQuery<Factura> query = em.createQuery("SELECT f FROM Factura f WHERE f.id = :id", Factura.class);
			return query.setParameter("id", facturaId).getSingleResult();
		} catch (Exception err) {
			throw new Exception("La factura no existe!");
		}
	}
	

	
	@Transactional
	public void asignarCategoriaAProducto(Long productoId, Long categoriaId) throws Exception {
		Producto producto = getProductoById(productoId);
		if(producto == null) {
			throw new Exception("El producto con ID: " + productoId + " no existe!");
		}
		
		Categoria categoria = getCategoriaById(categoriaId);
		if(categoria == null) {
			throw new Exception("La categoria con ID: " + categoriaId + " no existe!");
		}
		
		producto.setCategoria(categoria);
		em.merge(producto);
	}
	

	
	@Transactional
	public Factura crearFactura(Long clienteId, String numeroFactura, List<Long> productosIds, List<Integer> cantidades) throws Exception {
		
		if(productosIds.size() != cantidades.size()) {
			throw new Exception("La cantidad de productos y cantidades no coincide!");
		}
		
		Cliente cliente = getClienteById(clienteId);
		if(cliente == null) {
			throw new Exception("El cliente con ID: " + clienteId + " no existe!");
		}
		
		Factura factura = new Factura(numeroFactura, cliente);
		em.persist(factura);
		
		for(int i = 0; i < productosIds.size(); i++) {
			Long productoId = productosIds.get(i);
			Integer cantidad = cantidades.get(i);
			
			Producto producto = getProductoById(productoId);
			if(producto == null) {
				throw new Exception("El producto con ID: " + productoId + " no existe!");
			}
			
			if(producto.getStock() < cantidad) {
				throw new Exception("Stock insuficiente para el producto: " + producto.getNombre());
			}
			
			DetalleFactura detalle = new DetalleFactura(factura, producto, cantidad);
			factura.getDetalles().add(detalle);
			em.persist(detalle);
			
			// Actualizar stock
			producto.setStock(producto.getStock() - cantidad);
			em.merge(producto);
		}
		
		factura.calcularTotal();
		em.merge(factura);
		em.flush();
		
		return factura;
	}
	

	
	@Transactional
	public List<Cliente> listarClientes() {
		TypedQuery<Cliente> query = em.createQuery("SELECT c FROM Cliente c", Cliente.class);
		return query.getResultList();
	}
	
	@Transactional
	public List<Producto> listarProductos() {
		TypedQuery<Producto> query = em.createQuery("SELECT p FROM Producto p", Producto.class);
		return query.getResultList();
	}
	
	@Transactional
	public List<Factura> listarFacturas() {
		TypedQuery<Factura> query = em.createQuery("SELECT f FROM Factura f", Factura.class);
		return query.getResultList();
	}
}