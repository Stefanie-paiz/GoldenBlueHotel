package Esfe.GoldenBlueHotel.Modelos;

public class Reservacion {
    private String fechaReservacion;
    private String horaEntrada;
    private String horaSalida;
    private String estado; // Puede ser "Disponible" o "Reservado"
    private Cliente cliente;
    private Catalogo catalogo;
    private Rol rol;

    public Reservacion(String fechaReservacion,  String horaEntrada, String horaSalida, String estado, Cliente cliente, Catalogo catalogo, Rol rol) {
        this.fechaReservacion = fechaReservacion;
        this.horaEntrada = horaEntrada;
        this.horaSalida = horaSalida;
        this.estado = estado;
        this.cliente = cliente;
        this.catalogo = catalogo;
        this.rol = rol;
    }

    public String getFechaReservacion() {
        return fechaReservacion;
    }

    public void setFechaReservacion(String fechaReservacion) {
        this.fechaReservacion = fechaReservacion;
    }


    public String getHoraEntrada() {
        return horaEntrada;
    }

    public void setHoraEntrada(String horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public String getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(String horaSalida) {
        this.horaSalida = horaSalida;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Catalogo getCatalogo() {
        return catalogo;
    }

    public void setCatalogo(Catalogo catalogo) {
        this.catalogo = catalogo;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {

        this.rol =  rol;
    }
}