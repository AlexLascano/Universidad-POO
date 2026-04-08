public class Profesor {
    public String nombre;
    public String materia;

    private String cedula;
    private double salario;

    public Profesor(String nombre, String materia, String cedula, double salario){
        this.nombre=nombre;
        this.materia=materia;
        this.cedula=cedula;
        this.salario=salario;
    }

    public void mostrarInformacion(){
        System.out.println("=== Profesor ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Materia: " + materia);
        System.out.println("Cedula: " + cedula);
        System.out.println("Salario: " + salario);
    }

    public double calcularSalarioAnual(){
        return salario * 12;
    }
}
