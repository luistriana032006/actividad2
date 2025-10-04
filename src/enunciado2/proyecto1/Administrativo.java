package enunciado2.proyecto1;
public class Administrativo extends Persona {

    // --- ATRIBUTOS PROPIOS Y ENCAPSULADOS ---
    private String cargo;
    private String area;

    // --- CONSTRUCTOR ---
    public Administrativo(String nombre, String apellido, String tipoDocumento, String numeroDocumento, String cargo, String area) {
        // Llamamos al constructor de Persona
        super(nombre, apellido, tipoDocumento, numeroDocumento);
        this.cargo = cargo;
        this.area = area;
    }

    // --- GETTERS Y SETTERS PROPIOS ---
    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }
    
    // --- SOBREESCRITURA DE MÉTODO ---
    @Override
    public String mostrarInformacion() {
        return super.mostrarInformacion() + " | Cargo: " + cargo + " | Área: " + area;
    }
}
