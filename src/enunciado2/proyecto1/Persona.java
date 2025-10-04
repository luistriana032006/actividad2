package enunciado2.proyecto1;

public class Persona {
    // --- ATRIBUTOS ENCAPSULADOS ---
    // Son 'private' para que solo se pueda acceder a ellos a través de los métodos de la clase.
    private String nombre;
    private String apellido;
    private String tipoDocumento;
    private String numeroDocumento;

    // --- CONSTRUCTOR ---
    // Permite inicializar un objeto de la clase con valores específicos.
    public Persona(String nombre, String apellido, String tipoDocumento, String numeroDocumento) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
    }

    // --- MÉTODOS GETTERS Y SETTERS ---
    // Permiten leer (get) y modificar (set) los atributos privados desde fuera de la clase.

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

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    // --- MÉTODO PARA MOSTRAR INFORMACIÓN ---
    // Un método general que las clases hijas podrán usar o redefinir.
    public String mostrarInformacion() {
        return "Nombre: " + nombre + " " + apellido + " | Documento: " + tipoDocumento + " " + numeroDocumento;
    }
}