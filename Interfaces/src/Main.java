import interfaces.Animal;
import interfaces.Gato;
import interfaces.IAnimal;
import interfaces.Perro;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<IAnimal> animales = new ArrayList<IAnimal>();
        Scanner sc = new Scanner(System.in);
        String nombre;
        int opc;
        do {
            menu();
            System.out.print("Ingrese una opcion: ");
            opc = Integer.parseInt(sc.nextLine());

            switch (opc) {
                case 1:{
                    System.out.println("Ingrese el nombre del gato");
                    nombre = sc.nextLine();
                    animales.add(new Gato(nombre));
                }break;
                case 2:{
                    System.out.println("Ingrese el nombre del perro");
                    nombre = sc.nextLine();
                    animales.add(new Perro(nombre));
                }break;
                case 3:{
                    for(IAnimal animal : animales){
                        if(animal instanceof Gato){
                            Gato g = (Gato) animal;
                            System.out.println("Nombre: "+ g.getNombre());
                            System.out.println("Tipo: " + g.tipoAnimal());
                            System.out.println("Comunicacion: " + g.comunicarse());
                        }
                        if(animal instanceof Perro){
                            Perro p = (Perro) animal;
                            System.out.println("Nombre: " + p.getNombre());
                            System.out.println("Tipo: " + p.tipoAnimal());
                            System.out.println("Comunicacion: " + p.comunicarse());
                        }
                    }
                }break;
                case 4:{
                    for(IAnimal animal : animales){
                        if(animal instanceof Gato){
                            Animal g = (Animal) animal;
                            System.out.println("Nombre: "+ g.getNombre());
                            System.out.println("Tipo: " + g.tipoAnimal());
                            System.out.println("Comunicacion: " + g.comunicarse());
                        }
                    }
                }break;
                case 5:{
                    for(IAnimal animal : animales){
                        if(animal instanceof Perro){
                            Animal p = (Animal) animal;
                            System.out.println("Nombre: " + p.getNombre());
                            System.out.println("Tipo: " + p.tipoAnimal());
                            System.out.println("Comunicacion: " + p.comunicarse());
                        }
                    }
                }break;

            }
        } while (opc != 6);
    }


    public static void menu(){
        System.out.println("1. Ingrese Gato");
        System.out.println("2. Ingrese Perro");
        System.out.println("3. Imprimir listado");
        System.out.println("4. Mostrar Gato");
        System.out.println("5. Mostrar Perro");
        System.out.println("6. Salir");
    }
}