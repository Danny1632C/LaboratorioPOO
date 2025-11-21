/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoprofesor;
import java.util.Scanner;
import java.util.ArrayList;

/**
 *
 * @author USER
 */
public class Estudiante {
    private String nombre;
    private String id ;
    private double nota ;
    private String estado ;
    Scanner sc = new Scanner (System.in);
      private ArrayList<Estudiante> estudiantes = new ArrayList();

    //getts and setters

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public void ingresarEstudiante(){
double total=0;
        System.out.println("Ingres el nombre del estudiante:");
        nombre = sc.nextLine();
        System.out.println("Ingres el id del estudiante:");
        id = sc.nextLine();
        System.out.println("Ingrese el numero de notas :");
        int num = sc.nextInt();
        System.out.println("Ingrese la notas del estudiante:");
        for (int i = 0; i < num ; i++) {
            System.out.println(" Ingres la nota"+(i+1)+":");
            double notas = sc.nextDouble();
            total = total + notas ;
       nota = total/num;
        }
        
   
    }
    public void estudianteEstado(){
    if (nota >= 18 && nota <= 20) {
            estado = "Aprueba : Excelente";
        } else if (nota >= 16 && nota < 18) {
            estado = "Aprueba : Bueno";
        } else if (nota >= 14 && nota < 16) {
            estado = "Aprueba : Regular";
        } else if (nota >= 0 && nota < 14) {
            estado = "Desaprobado : Riesgo";
        } else {
            estado = "Nota inválida";
        }

}
    public void mostrarEstudiante(){
         System.out.println("El nombre del estudainte es  : "+ nombre );
        System.out.println("El id del estudiante es  : "+ id);
        System.out.println("La nota promedidad del estudiante sera  : " +nota);
        System.out.println("El estado del alumno: "+ estado ); 
            System.out.println("---------------------------------");
        if(estudiantes!=null){
            System.out.println("Estudiante Asignado");
            for(Estudiante est: estudiantes){
                est.mostrarEstudiante();

    }
        }else{
            System.out.println("Estudiante no registrado");

   }
}
}
    
  
   


