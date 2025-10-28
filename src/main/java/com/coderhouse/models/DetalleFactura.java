package com.coderhouse.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Detalles_Factura")
public class DetalleFactura {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch = FetchType.EAGER)
	private Factura factura;
	
	@ManyToOne(fetch = FetchType.EAGER)
	private Producto producto;
	
	@Column(name = "Cantidad", nullable = false)
	private Integer cantidad;
	
	@Column(name = "Precio_Unitario", nullable = false)
	private Double precioUnitario;
	
	@Column(name = "Subtotal", nullable = false)
	private Double subtotal;
	
	public DetalleFactura() {
		super();
	}
	
	public DetalleFactura(Factura factura, Producto producto, Integer cantidad) {
		super();
		this.factura = factura;
		this.producto = producto;
		this.cantidad = cantidad;
		this.precioUnitario = producto.getPrecio();
		this.subtotal = this.precioUnitario * cantidad;
	}

	
	public void calcularSubtotal() {
		this.subtotal = this.precioUnitario * this.cantidad;
	}


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Factura getFactura() {
		return factura;
	}

	public void setFactura(Factura factura) {
		this.factura = factura;
	}

	public Producto getProducto() {
		return producto;
	}

	public void setProducto(Producto producto) {
		this.producto = producto;
	}

	public Integer getCantidad() {
		return cantidad;
	}

	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
		calcularSubtotal();
	}

	public Double getPrecioUnitario() {
		return precioUnitario;
	}

	public void setPrecioUnitario(Double precioUnitario) {
		this.precioUnitario = precioUnitario;
		calcularSubtotal();
	}

	public Double getSubtotal() {
		return subtotal;
	}

	public void setSubtotal(Double subtotal) {
		this.subtotal = subtotal;
	}

	@Override
	public String toString() {
		return "DetalleFactura [id=" + id + ", producto=" + producto.getNombre() + ", cantidad=" + cantidad 
				+ ", precioUnitario=" + precioUnitario + ", subtotal=" + subtotal + "]";
	}
}