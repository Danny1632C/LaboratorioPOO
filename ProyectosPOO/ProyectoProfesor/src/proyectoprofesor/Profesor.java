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
public class Profesor {
    private int id;
    private String nombre;
    private String apellido;
    private String departamento;
    private Materia materia;
    private Estudiante estudiante;
    Scanner sc = new Scanner(System.in);
    private ArrayList<Materia> materias = new ArrayList<>();
        private ArrayList<Estudiante> estudiantes = new ArrayList();
    
    //getters and setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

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

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public Materia getMateria() {
        return materia;
        
    }
/////////////////////////////////////////////////////////
    public void setMateria(Materia materia) {
        this.materia = materia;
        materias.add(materia);
    }
/////////////////////////////////////////////////////////
    public ArrayList<Materia> getMaterias() {
        return materias;
    }

    public void setMaterias(ArrayList<Materia> materias) {
        this.materias = materias;
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(ArrayList<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }
    
    
    
    //Metodos
    
    public void registrarProfesor(){
        System.out.print("Ingrese el id: ");
        id = sc.nextInt();
        sc.nextLine();
        System.out.print("Ingrese el Nombre: ");
        nombre = sc.nextLine();
        System.out.print("Ingrese el Apellido: ");
        apellido = sc.nextLine();
        System.out.print("Ingrese el departamento:  ");
        departamento = sc.nextLine();
        System.out.print("El docente ha sido registrado!!");
    }
    
    public void mostrarProfesor(){
        System.out.println("ID: " +  id);
        System.out.println("Nombre: " +  nombre);
        System.out.println("Apellido: " + apellido);
        System.out.println("Departamento: " + departamento);
        
        if(materias!=null){
            System.out.println("Materia asignada");
            for(Materia m: materias ){
                m.mostrarMaterias();
                
                System.out.println("----------------------------");
            }
            
        }else{
            System.out.println("El docente no tiene un materia");
            
        
    }
    }
}


