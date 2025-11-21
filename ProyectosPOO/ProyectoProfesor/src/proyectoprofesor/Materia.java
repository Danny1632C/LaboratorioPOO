/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoprofesor;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author USER
 */
public class Materia {
    private String nrc;
    private String nombre;
    private int horas;
    private String carrera;
       private ArrayList<Estudiante> estudiantes = new ArrayList();
    Scanner sc = new Scanner(System.in);
    //getters and setters

    public String getNrc() {
        return nrc;
    }

    public void setNrc(String nrc) {
        this.nrc = nrc;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }
    
    
    //Metodos
    public void registrarMateria(){
        System.out.print("Ingrese el NRC: ");
        nrc = sc.nextLine();
        System.out.print("Ingrese el nombre de la materia: ");
        nombre = sc.nextLine();
        System.out.print("Ingrese las horas: ");
        horas = sc.nextInt();
        sc.nextLine();
        System.out.print("Ingrese la Carrera: ");
        carrera = sc.nextLine();  
    }
    
    public void mostrarMaterias(){
        System.out.println("NRC: " + nrc);
        System.out.println("Materia: " + nombre);
        System.out.println("Horas: " + horas);
        System.out.println("Carrera: " + carrera);
    }
    public void agregarEstudiante(Estudiante estudiante){
        estudiantes.add(estudiante);
}

}