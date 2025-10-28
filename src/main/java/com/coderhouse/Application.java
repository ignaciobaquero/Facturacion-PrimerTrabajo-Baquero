package com.coderhouse;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.coderhouse.dao.DaoFactory;
import com.coderhouse.models.Categoria;
import com.coderhouse.models.Cliente;
import com.coderhouse.models.Factura;
import com.coderhouse.models.Producto;

@SpringBootApplication
public class Application implements CommandLineRunner {
	
	@Autowired
	private DaoFactory dao;

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		
		try {
			

			System.out.println("=== CREANDO CATEGORIAS ===");
			
			Categoria cat1 = new Categoria("Bebidas", "Bebidas frías y calientes");
			Categoria cat2 = new Categoria("Golosinas", "Caramelos, chocolates y dulces");
			Categoria cat3 = new Categoria("Snacks", "Papas fritas, palitos, etc");
			Categoria cat4 = new Categoria("Cigarrillos", "Productos de tabaco");
			Categoria cat5 = new Categoria("Lacteos", "Leche, yogurt, quesos");
			
			dao.persistirCategoria(cat1);
			dao.persistirCategoria(cat2);
			dao.persistirCategoria(cat3);
			dao.persistirCategoria(cat4);
			dao.persistirCategoria(cat5);
			
			System.out.println("Categorias creadas exitosamente");
			

			System.out.println("\n=== CREANDO PRODUCTOS ===");
			
			Producto prod1 = new Producto("Coca Cola 500ml", "Gaseosa Coca Cola", 500.0, 50, "BEB001");
			Producto prod2 = new Producto("Agua Mineral 500ml", "Agua sin gas", 300.0, 100, "BEB002");
			Producto prod3 = new Producto("Cerveza Quilmes", "Cerveza rubia", 450.0, 30, "BEB003");
			
			Producto prod4 = new Producto("Chocolate Milka", "Chocolate con leche", 350.0, 40, "GOL001");
			Producto prod5 = new Producto("Caramelos Sugus", "Caramelos masticables", 200.0, 60, "GOL002");
			Producto prod6 = new Producto("Alfajor Havanna", "Alfajor de dulce de leche", 400.0, 35, "GOL003");
			
			Producto prod7 = new Producto("Papas Lays", "Papas fritas sabor original", 350.0, 45, "SNK001");
			Producto prod8 = new Producto("Palitos Pepsico", "Snack salado", 250.0, 50, "SNK002");
			
			Producto prod9 = new Producto("Marlboro Box", "Cigarrillos rubios", 1200.0, 20, "CIG001");
			
			Producto prod10 = new Producto("Yogurt Ser", "Yogurt bebible", 280.0, 25, "LAC001");
			
			dao.persistirProducto(prod1);
			dao.persistirProducto(prod2);
			dao.persistirProducto(prod3);
			dao.persistirProducto(prod4);
			dao.persistirProducto(prod5);
			dao.persistirProducto(prod6);
			dao.persistirProducto(prod7);
			dao.persistirProducto(prod8);
			dao.persistirProducto(prod9);
			dao.persistirProducto(prod10);
			
			System.out.println("Productos creados exitosamente");
			

			System.out.println("\n=== ASIGNANDO CATEGORIAS A PRODUCTOS ===");
			
			dao.asignarCategoriaAProducto(prod1.getId(), cat1.getId());
			dao.asignarCategoriaAProducto(prod2.getId(), cat1.getId());
			dao.asignarCategoriaAProducto(prod3.getId(), cat1.getId());
			
			dao.asignarCategoriaAProducto(prod4.getId(), cat2.getId());
			dao.asignarCategoriaAProducto(prod5.getId(), cat2.getId());
			dao.asignarCategoriaAProducto(prod6.getId(), cat2.getId());
			
			dao.asignarCategoriaAProducto(prod7.getId(), cat3.getId());
			dao.asignarCategoriaAProducto(prod8.getId(), cat3.getId());
			
			dao.asignarCategoriaAProducto(prod9.getId(), cat4.getId());
			
			dao.asignarCategoriaAProducto(prod10.getId(), cat5.getId());
			
			System.out.println("Categorias asignadas exitosamente");
			

			System.out.println("\n=== CREANDO CLIENTES ===");
			
			Cliente cliente1 = new Cliente("Juan", "Perez", 30123456, "juan.perez@email.com", "1145678901");
			Cliente cliente2 = new Cliente("Maria", "Gonzalez", 28765432, "maria.gonzalez@email.com", "1156789012");
			Cliente cliente3 = new Cliente("Carlos", "Rodriguez", 35987654, "carlos.rodriguez@email.com", "1167890123");
			Cliente cliente4 = new Cliente("Ana", "Martinez", 26543210, "ana.martinez@email.com", "1178901234");
			Cliente cliente5 = new Cliente("Pedro", "Lopez", 32456789, "pedro.lopez@email.com", "1189012345");
			
			dao.persistirCliente(cliente1);
			dao.persistirCliente(cliente2);
			dao.persistirCliente(cliente3);
			dao.persistirCliente(cliente4);
			dao.persistirCliente(cliente5);
			
			System.out.println("Clientes creados exitosamente");
			

			System.out.println("\n=== CREANDO FACTURAS ===");
			
	
			List<Long> productosFactura1 = Arrays.asList(prod1.getId(), prod2.getId(), prod3.getId());
			List<Integer> cantidadesFactura1 = Arrays.asList(2, 3, 1);
			
			Factura factura1 = dao.crearFactura(cliente1.getId(), "FAC-001", productosFactura1, cantidadesFactura1);
			System.out.println("Factura 1 creada: " + factura1);
			
		
			List<Long> productosFactura2 = Arrays.asList(prod4.getId(), prod5.getId(), prod6.getId());
			List<Integer> cantidadesFactura2 = Arrays.asList(1, 2, 3);
			
			Factura factura2 = dao.crearFactura(cliente2.getId(), "FAC-002", productosFactura2, cantidadesFactura2);
			System.out.println("Factura 2 creada: " + factura2);
			

			List<Long> productosFactura3 = Arrays.asList(prod7.getId(), prod8.getId(), prod1.getId(), prod2.getId());
			List<Integer> cantidadesFactura3 = Arrays.asList(2, 1, 1, 2);
			
			Factura factura3 = dao.crearFactura(cliente3.getId(), "FAC-003", productosFactura3, cantidadesFactura3);
			System.out.println("Factura 3 creada: " + factura3);
			
	
			List<Long> productosFactura4 = Arrays.asList(prod6.getId(), prod7.getId(), prod10.getId());
			List<Integer> cantidadesFactura4 = Arrays.asList(2, 1, 2);
			
			Factura factura4 = dao.crearFactura(cliente4.getId(), "FAC-004", productosFactura4, cantidadesFactura4);
			System.out.println("Factura 4 creada: " + factura4);
			

			List<Long> productosFactura5 = Arrays.asList(prod9.getId(), prod3.getId(), prod1.getId());
			List<Integer> cantidadesFactura5 = Arrays.asList(1, 2, 2);
			
			Factura factura5 = dao.crearFactura(cliente5.getId(), "FAC-005", productosFactura5, cantidadesFactura5);
			System.out.println("Factura 5 creada: " + factura5);
			

			System.out.println("\n=== RESUMEN DEL SISTEMA ===");
			
			List<Cliente> clientes = dao.listarClientes();
			System.out.println("\nTotal de clientes: " + clientes.size());
			
			List<Producto> productos = dao.listarProductos();
			System.out.println("Total de productos: " + productos.size());
			
			List<Factura> facturas = dao.listarFacturas();
			System.out.println("Total de facturas: " + facturas.size());
			
			double totalVentas = facturas.stream().mapToDouble(Factura::getTotal).sum();
			System.out.println("Total de ventas: $" + totalVentas);
			
			System.out.println("\n=== DETALLE DE FACTURAS ===");
			for(Factura f : facturas) {
				System.out.println("\n" + f);
				System.out.println("Cliente: " + f.getCliente().getNombre() + " " + f.getCliente().getApellido());
				System.out.println("Items:");
				f.getDetalles().forEach(detalle -> {
					System.out.println("  - " + detalle.getProducto().getNombre() + 
							" x" + detalle.getCantidad() + 
							" = $" + detalle.getSubtotal());
				});
			}
			
			System.out.println("\n=== STOCK ACTUALIZADO ===");
			productos.forEach(p -> {
				System.out.println(p.getNombre() + " - Stock: " + p.getStock());
			});
					
		} catch(Exception err) {
			System.err.println("ERROR: " + err.getMessage());
			err.printStackTrace();
		}
		
	}
}