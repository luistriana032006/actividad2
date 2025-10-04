package enunciado2.proyecto1;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // --- CREACIÓN DE OBJETOS DOCENTE ---
        List<Docente> docentes = new ArrayList<>();
        docentes.add(new Docente("Carlos", "Ruiz", "CC", "10203040", "Matemáticas", 3500000));
        docentes.add(new Docente("Ana", "Gomez", "CC", "10203041", "Física Cuántica", 4200000));
        docentes.add(new Docente("Luisa", "Perez", "CC", "10203042", "Literatura", 3100000));
        docentes.add(new Docente("Juan", "Castro", "CE", "20304050", "Biología", 3800000));
        docentes.add(new Docente("Maria", "Diaz", "CC", "10203043", "Química Orgánica", 4100000));
        docentes.add(new Docente("Pedro", "Mora", "CC", "10203044", "Historia Universal", 3200000));
        docentes.add(new Docente("Sofia", "Lara", "PAS", "30405060", "Artes Plásticas", 2900000));
        docentes.add(new Docente("Miguel", "Leon", "CC", "10203045", "Educación Física", 2800000));
        docentes.add(new Docente("Laura", "Vega", "CC", "10203046", "Ingeniería de Software", 5500000));
        docentes.add(new Docente("Andres", "Rojas", "CE", "40506070", "Cálculo Vectorial", 4800000));

        // --- CREACIÓN DE OBJETOS ADMINISTRATIVO ---
        List<Administrativo> administrativos = new ArrayList<>();
        administrativos.add(new Administrativo("Elena", "Ramirez", "CC", "20304051", "Secretaria", "Rectoría"));
        administrativos.add(new Administrativo("Jorge", "Sosa", "CC", "20304052", "Coordinador", "Bienestar Universitario"));
        administrativos.add(new Administrativo("Paula", "Nuñez", "CC", "20304053", "Asistente Contable", "Financiera"));
        administrativos.add(new Administrativo("David", "Cortes", "CE", "50607080", "Jefe de Sistemas", "Tecnología"));
        administrativos.add(new Administrativo("Carmen", "Silva", "CC", "20304054", "Recepcionista", "Admisiones"));
        administrativos.add(new Administrativo("Ricardo", "Peña", "CC", "20304055", "Analista de RH", "Recursos Humanos"));
        administrativos.add(new Administrativo("Beatriz", "Ochoa", "PAS", "60708090", "Directora de Programa", "Ingenierías"));
        administrativos.add(new Administrativo("Samuel", "Gil", "CC", "20304056", "Tesorero", "Financiera"));
        administrativos.add(new Administrativo("Monica", "Fajardo", "CC", "20304057", "Auxiliar de Biblioteca", "Biblioteca"));
        administrativos.add(new Administrativo("Daniel", "Camacho", "CE", "70809010", "Celador", "Seguridad"));

        // --- CREACIÓN DE OBJETOS PROVEEDOR ---
        List<Proveedor> proveedores = new ArrayList<>();
        proveedores.add(new Proveedor("Oscar", "Vargas", "CC", "30405061", "Papelería Mundial", "Suministros de Oficina"));
        proveedores.add(new Proveedor("Isabel", "Guerrero", "NIT", "800123456-1", "Limpieza Total S.A.S", "Aseo y Mantenimiento"));
        proveedores.add(new Proveedor("Fernando", "Torres", "CC", "30405062", "PC-Tech", "Equipos de Cómputo"));
        proveedores.add(new Proveedor("Gabriela", "Luna", "CE", "80901020", "Café del Bosque", "Cafetería"));
        proveedores.add(new Proveedor("Roberto", "Salas", "NIT", "900789123-4", "Seguridad Atlas", "Vigilancia Privada"));
        proveedores.add(new Proveedor("Patricia", "Blanco", "CC", "30405063", "Impresores Aliados", "Impresión y Publicidad"));
        proveedores.add(new Proveedor("Hernando", "Reyes", "PAS", "90102030", "Constructora Central", "Obras Civiles"));
        proveedores.add(new Proveedor("Adriana", "Campos", "NIT", "801234567-8", "Internet Veloz", "Conectividad"));
        proveedores.add(new Proveedor("Raul", "Jimenez", "CC", "30405064", "Muebles & Diseño", "Mobiliario"));
        proveedores.add(new Proveedor("Valeria", "Navas", "CE", "10203040", "Transportes Rápidos", "Logística y Transporte"));
        
        // --- MOSTRAR INFORMACIÓN EN CONSOLA ---
        System.out.println("======================================");
        System.out.println("           LISTA DE DOCENTES");
        System.out.println("======================================");
        for (Docente docente : docentes) {
            System.out.println(docente.mostrarInformacion());
        }

        System.out.println("\n======================================");
        System.out.println("        LISTA DE ADMINISTRATIVOS");
        System.out.println("======================================");
        for (Administrativo admin : administrativos) {
            System.out.println(admin.mostrarInformacion());
        }

        System.out.println("\n======================================");
        System.out.println("         LISTA DE PROVEEDORES");
        System.out.println("======================================");
        for (Proveedor proveedor : proveedores) {
            System.out.println(proveedor.mostrarInformacion());
        }
    }
}
