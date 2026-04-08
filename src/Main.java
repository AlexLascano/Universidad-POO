public class Main {
    public static void main(String[] args){
        Estudiante estudiante1= new Estudiante("Alex Lascano", "Desarrollador de Software", 20, 17.26);
        estudiante1.mostrarInformacion();
        System.out.println("Estado: " + estudiante1.aprobado());

        Curso curso1= new Curso("Programacion","MDF-784", 4, 10);
        curso1.mostrarInformacion();
        System.out.println("Cupo: " + curso1.cuposDispobles(11));

        Profesor profesor1= new Profesor("Juan Carlos", "Programacion", "1750949818", 1200);
        profesor1.mostrarInformacion();
        System.out.println("Salario Anual: " + profesor1.calcularSalarioAnual());
    }
}