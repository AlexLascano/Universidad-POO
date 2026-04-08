public class Estudiante {
    public String nombre;
    public  String carrera;

    private int edad;
    private double promedio;

    public Estudiante(String nombre, String carrera, int edad, double promedio){
        this.nombre=nombre;
        this.carrera=carrera;
        this.edad=edad;
        this.promedio=promedio;

    }
    public void mostrarInformacion(){
        System.out.println("========= Estudiante =========");
        System.out.println("Nombre: "+nombre);
        System.out.println("Carrera: "+carrera);
        System.out.println("Edad: "+edad);
        System.out.println("Promedio: "+promedio);
    }
    public String aprobado(){
        if (promedio>=14){
            return ("Aprobado");
        }else {
            return ("Reprobado");
        }
    }
}
