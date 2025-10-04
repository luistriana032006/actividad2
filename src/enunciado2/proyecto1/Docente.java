package enunciado2.proyecto1;

public class Docente extends Persona {

    // --- ATRIBUTOS PROPIOS Y ENCAPSULADOS ---
    private String especialidad;
    private double salario;

    // --- CONSTRUCTOR ---
    public Docente(String nombre, String apellido, String tipoDocumento, String numeroDocumento, String especialidad, double salario) {
        // 'super()' llama al constructor de la clase padre (Persona) para inicializar los atributos heredados.
        // DEBE ser la primera línea del constructor de la clase hija.
        super(nombre, apellido, tipoDocumento, numeroDocumento);
        this.especialidad = especialidad;
        this.salario = salario;
    }

    // --- GETTERS Y SETTERS PROPIOS ---
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
    
    // --- SOBREESCRITURA DE MÉTODO ---
    // @Override indica que estamos reemplazando el comportamiento de un método de la clase padre.
    @Override
    public String mostrarInformacion() {
        // Llamamos al método original del padre con 'super' y le añadimos la información específica del docente.
        return super.mostrarInformacion() + " | Especialidad: " + especialidad + " | Salario: $" + salario;
    }
}
