package Esfe.GoldenBlueHotel.Modelos;

public class Cliente {
    private String nombre;
    private String apellido;
    private String DUI;
    private String telefono;

    public Cliente(String nombre, String apellido, String DUI, String telefono) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.DUI = DUI;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
 
    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getEmail() {
        return DUI;
    }

    public void setEmail(String DUI) {
        this.DUI = DUI;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
} 

