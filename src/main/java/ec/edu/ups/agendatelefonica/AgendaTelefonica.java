/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.ups.agendatelefonica;
import ec.edu.ups.agendatelefonica.clases.OperadoraTelefonica;
import ec.edu.ups.agendatelefonica.clases.Persona;
import ec.edu.ups.agendatelefonica.clases.Telefono;
import java.util.Date;
import java.util.Scanner;
import java.util.ArrayList;
/**
 *
 * @author USER
 */
public class AgendaTelefonica {

     public static void main(String []args){
         Scanner teclado = new Scanner(System.in);
         ArrayList<Persona> usuarios = new ArrayList();
         ArrayList<OperadoraTelefonica> operadoras = new ArrayList();
//         ArrayList<Telefono> contactos = new ArrayList();
         String continuar = "N";
         int opcion = teclado.nextInt();
        do{
            System.out.println("___Menu____");
            System.out.println("1.Registrar Contactos");
            System.out.println("2.Registrar Operadoras");
            System.out.println("3.Registrar Telefonos");
            System.out.println("4.Salir");
            System.out.println("Ingrese una opcion: ");
            opcion = teclado.nextInt();
          switch(opcion){
              case 1:{
                   do {
                      System.out.println("Ingresa la cedula: ");
                      String id = teclado.next();
                      System.out.println("Ingresa el nombre: ");
                      String nombre = teclado.next();
                      System.out.println("Ingrese su fecha de nacimiento: ");
                      System.out.println("Dia: ");
                      int dia = teclado.nextInt();
                      System.out.println("Mes: ");
                      int mes = teclado.nextInt();
                      System.out.println("Anio: ");
                      int anio = teclado.nextInt();
                      Date fechaN = new Date(anio - 1900, mes - 1, dia);

                      Persona personas = new Persona();
                      personas.setCedula(id);
                      personas.setNombre(nombre);
                      personas.setFechaNacimiento(fechaN);
                      usuarios.add(personas);
                      System.out.println("¿Desea ingresar otra persona? (S/N)");
                      continuar = teclado.next();
                  } while (continuar.equalsIgnoreCase("S"));

                  for (Persona perso : usuarios) {
                      System.out.println(perso);
                  }
                  break;
              }
              case 2:{
                  do {
                      System.out.println("Ingresa el codigo de la operadora");
                      int codigo = teclado.nextInt();
                      System.out.println("Ingresa el nombre de la operadora: ");
                      String nombre = teclado.next();

                      OperadoraTelefonica operadora = new OperadoraTelefonica();
                      operadora.setCodigo(codigo);
                      operadora.setNombre(nombre);
                      operadoras.add(operadora);

                      System.out.println("¿Desea ingresar otra operadora? (S/N)");
                      continuar = teclado.next();
                  } while (continuar.equalsIgnoreCase("S"));

                  for (OperadoraTelefonica operador : operadoras) {
                      System.out.println(operador);
                  }  
                  break;
              }
              case 3:{
//                  do {
//                      System.out.println("Ingresa el numero: ");
//                      int numero = teclado.nextInt();
//                      System.out.println("Ingresa el tipo de plan: ");
//                      String tipo = teclado.next();
//                      
//                      Telefono numeros = new Telefono();
//                      numeros.setNumero(numero);
//                      numeros.setTipo(tipo);
//                      contactos.add(numeros);
//                      
//
//                      System.out.println("¿Desea ingresar otra operadora? (S/N)");
//                      continuar = teclado.next();
//                  } while (continuar.equalsIgnoreCase("S"));
//
//                  for (Telefono contacto : contactos) {
//                      System.out.println(contacto);
//                  }
//                  break;
              }
          }          
       }while(opcion!=4);

      
  }
}
