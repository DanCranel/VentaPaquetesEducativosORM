package ec.edu.ups.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Venta {

    @Id
    private int idVenta;

    private LocalDate fechaVenta;
    private double total;

    @ManyToOne
    private Cliente cliente;

    @ManyToOne
    private PaqueteEducativo paqueteEducativo;

    public Venta() {
    }

    public Venta(int idVenta, LocalDate fechaVenta, double total,
                 Cliente cliente, PaqueteEducativo paqueteEducativo) {
        this.idVenta = idVenta;
        this.fechaVenta = fechaVenta;
        this.total = total;
        this.cliente = cliente;
        this.paqueteEducativo = paqueteEducativo;
    }

    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public LocalDate getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(LocalDate fechaVenta) {
        this.fechaVenta = fechaVenta;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public PaqueteEducativo getPaqueteEducativo() {
        return paqueteEducativo;
    }

    public void setPaqueteEducativo(PaqueteEducativo paqueteEducativo) {
        this.paqueteEducativo = paqueteEducativo;
    }
}