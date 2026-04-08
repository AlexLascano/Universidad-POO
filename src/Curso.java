public class Curso {
    public String nombre;
    public String codigo;

    private int credito;
    private int cuposMaximo;

    public Curso(String nombre, String codigo, int credito, int cuposMaximo){
        this.nombre=nombre;
        this.codigo=codigo;
        this.credito=credito;
        this.cuposMaximo=cuposMaximo;

    }

    public void mostrarInformacion(){
        System.out.println("=== Curso ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Codigo: " + codigo);
        System.out.println("Credito: " + credito);
        System.out.println("Cupo Maximo: " + cuposMaximo);
    }
    public String cuposDispobles(int estudiantesInscritos){
        if (estudiantesInscritos<cuposMaximo){
            return ("Hay cupos disponibles.");
        }else {
            return ("Curso lleno.");
        }
    }
}
