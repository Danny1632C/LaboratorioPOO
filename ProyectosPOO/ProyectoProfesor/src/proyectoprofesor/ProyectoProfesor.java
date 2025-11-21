/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectoprofesor;
import java.util.Scanner;
/**
 *
 * @author USER
 */
public class ProyectoProfesor {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        Profesor profesor = new Profesor();
        Materia materia = new Materia();
        Estudiante estudiante = new Estudiante();
        boolean continuar = true;
        
    
        do{
      System.out.println("\n......MENU DE OPCIONES.....");
            System.out.println("1. Registrar Profesor");
            System.out.println("2. Registrar Materia");
            System.out.println("3. Asignar Materia");
            System.out.println("4. Crear estudiante");
            System.out.println("5. Evaluar estudiante");
            System.out.println("6. Asignar estudiante");
            System.out.println("7. Mostrar Estudiante");
            System.out.println("8. Mostrar Profesor");
            System.out.print("Digite opcion: ");
            int op = sc.nextInt();
            sc.nextLine();

            
            switch(op){
                case 1:
                    profesor.registrarProfesor();
                    break;
                case 2:
                    materia.registrarMateria();
                    break;
                case 3:
                    if(profesor != null && materia != null){
                       profesor.setMateria(materia);
                        System.out.println("Materia asignada al profesor");
                    }
                    break;
                
                           case 4:
                        estudiante.ingresarEstudiante();
                    break;
                case 5:
                        estudiante.estudianteEstado();
                case 6:
                    if(materia != null && estudiante != null){
                        materia.agregarEstudiante(estudiante);
                    }else{
                        System.out.println("No se ha registrado ningun estudiante");
                    }
                    break;
                 case 7:
                    estudiante.mostrarEstudiante();
                    break;
                    case 8:
                    if(profesor!=null){
                        profesor.mostrarProfesor();
                    }else{
                        System.out.println("No se ha registrado a ningun profesor");
                    }
                    break;
                default:
                    continuar = false;
                    break;
            }
        }while(continuar);
 
    }
}

