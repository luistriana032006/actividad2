package enunciado2.proyecto1;

public class Proveedor extends Persona {

    // --- ATRIBUTOS PROPIOS Y ENCAPSULADOS ---
    private String nombreEmpresa;
    private String tipoServicio;

    // --- CONSTRUCTOR ---
    public Proveedor(String nombre, String apellido, String tipoDocumento, String numeroDocumento, String nombreEmpresa, String tipoServicio) {
        // Llamamos al constructor de Persona
        super(nombre, apellido, tipoDocumento, numeroDocumento);
        this.nombreEmpresa = nombreEmpresa;
        this.tipoServicio = tipoServicio;
    }

    // --- GETTERS Y SETTERS PROPIOS ---
    public String getNombreEmpresa() {
        return nombreEmpresa;
    }

    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }
    
    // --- SOBREESCRITURA DE MÉTODO ---
    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() + " | Empresa: " + nombreEmpresa + " | Servicio: " + tipoServicio;
    }
}
