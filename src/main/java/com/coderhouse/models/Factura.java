package com.coderhouse.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Facturas")
public class Factura {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "Numero_Factura", unique = true, nullable = false)
	private String numeroFactura;
	
	@ManyToOne(fetch = FetchType.EAGER)
	private Cliente cliente;
	
	@OneToMany(mappedBy = "factura", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	private List<DetalleFactura> detalles = new ArrayList<>();
	
	@Column(name = "Total", nullable = false)
	private Double total;
	
	@Column(name = "Fecha", nullable = false)
	private LocalDateTime fecha;
	
	public Factura() {
		super();
		this.fecha = LocalDateTime.now();
		this.total = 0.0;
	}
	
	public Factura(String numeroFactura, Cliente cliente) {
		super();
		this.numeroFactura = numeroFactura;
		this.cliente = cliente;
		this.fecha = LocalDateTime.now();
		this.total = 0.0;
	}


	public void calcularTotal() {
		this.total = detalles.stream()
			.mapToDouble(DetalleFactura::getSubtotal)
			.sum();
	}


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNumeroFactura() {
		return numeroFactura;
	}

	public void setNumeroFactura(String numeroFactura) {
		this.numeroFactura = numeroFactura;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public List<DetalleFactura> getDetalles() {
		return detalles;
	}

	public void setDetalles(List<DetalleFactura> detalles) {
		this.detalles = detalles;
	}

	public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	@Override
	public String toString() {
		return "Factura [id=" + id + ", numeroFactura=" + numeroFactura + ", total=" + total + ", fecha=" + fecha + "]";
	}
}