import java.util.Scanner;
public class Examen {
    static Scanner recibir = new Scanner(System.in);
    static String[] alumnos;
    static String[] materias;
    static double[][] calificaciones;
    static double[] promedios;
    static boolean alumnos_registrados= false;

    static int recibir_enteros(int min, int max){
        boolean repeticion = true;
        int devolver = 0;
        System.out.print(">");
        while(repeticion){
            String texto = recibir.nextLine();
            if(texto.matches("[0-9]+")){
                int numero = Integer.parseInt(texto);
                if(numero >= min && numero <= max){
                    devolver = numero;
                    repeticion = false;
                }else{
                    System.out.print(" ! Ingrese un entero válido: >");
                }
            }else{
                System.out.print(" ! Ingrese un entero: >");
            }
        }
        return devolver;
    }

    static double recibir_double(double min, double max){
        boolean repeticion = true;
        double devolver = 0.0;
        System.out.print(">");
        while(repeticion){
            String texto = recibir.nextLine();
            if(texto.matches("[0-9]+(\\.[0-9]+)?")){
                double numero = Double.parseDouble(texto);
                if(numero >= min && numero <= max){
                    devolver = numero;
                    repeticion = false;
                }else{
                    System.out.print(" ! Ingrese una calificación válida: >");
                }
            }else{
                System.out.print(" ! Ingrese una calificación: >");
            }
        }
        return devolver;
    }

    static public void main(String args[]){
        datos();
        configuracion();
        menu();
    }

    private static void menu() {
        System.out.print("========================================\n" +
                "        SISTEMA DE CALIFICACIONES\n" +
                "========================================\n");
        int max_opc = 5;
        max_opc += materias.length;
        for (int x=1; x <= max_opc;x++){
            System.out.print(x + ". ");
            imprimir_opciones(x, max_opc);
            System.out.println();
        }
        System.out.print("========================================\n"
                +"Selecciona una opción: ");
        int opcion = recibir_enteros(1,max_opc);
        redirigir(opcion,max_opc);
    }

    private static void redirigir(int opcion, int maxopc) {
        if(opcion==1){
            capturar_alumnos();
            menu();
        }else{
            if(opcion==maxopc){
                System.out.println("========================================");
                System.out.println("          Programa finalizado");
            } else if (opcion==maxopc-1) {
                //ordenar();
                menu();
            } else if (opcion==maxopc-2) {
                //mostrarpromedios();
                menu();
            } else if (opcion==maxopc-3) {
                //mostrar calificaciones();
                menu();
            } else{
                capturar_calificaciones(opcion);
                menu();
            }
        }
    }

    private static void capturar_calificaciones(int opcion) {
        if(alumnos_registrados) {
            System.out.println("========================================\n" +
                    "       CAPTURA DE CALIFICACIONES\n" +
                    "               -" + materias[opcion - 2] + "-\n" +
                    "========================================");
            for (int x = 0; x < calificaciones.length; x++) {
                System.out.print("Calificación de " + alumnos[x] + ": ");
                double calificacion = recibir_double(0, 10);
                calificaciones[x][opcion - 2] = calificacion;
            }

            System.out.println("\nCalificaciones registradas correctamente.");
        }else{
            System.out.println(" ! Ingrese los nombres de los alumnos \n" +
                               "   antes de comenzar con algun registro.");
        }
    }

    private static void capturar_alumnos() {
        System.out.println("========================================\n" +
                "           CAPTURA DE ALUMNOS\n" +
                "========================================");
        for (int x = 1; x <= alumnos.length; x++){
            System.out.print("Nombre del alumno "+ x + ": >");
            String nombre = recibir.nextLine();
            alumnos[x-1]= nombre;
        }
        System.out.println("\n Alumnos registrados correctamente.");
        alumnos_registrados = true;
    }

    private static void imprimir_opciones(int opcion, int maxopc) {
        if(opcion==1){
            System.out.print("Capturar alumnos");
        }else{
            if(opcion==maxopc){
                System.out.print("Salir");
            } else if (opcion==maxopc-1) {
                System.out.print("Ordenar alumnos por promedio");
            } else if (opcion==maxopc-2) {
                System.out.print("Mostrar promedios por alumno");
            } else if (opcion==maxopc-3) {
                System.out.print("Mostrar calificaciones");
            } else{
                System.out.print("Capturar calificaciones de " + materias[opcion-2]);
            }
        }
    }

    private static void configuracion() {
        System.out.print("========================================\n" +
                "        CONFIGURACIÓN DEL SISTEMA\n" +
                "========================================\n" +
                "Número de alumnos: ");
        int no_alumnos = recibir_enteros(1,100);
        alumnos = new String[no_alumnos];
        System.out.print("Número de materias: ");
        int no_materias = recibir_enteros(1,100);
        materias = new String[no_materias];
        for (int x = 0; x < materias.length; x++ ){
            System.out.print("Nombre de la materia " + (x+1)+ ": >");
            String materia = recibir.nextLine();
            materias[x] = materia;
        }
        calificaciones = new double[no_alumnos][no_materias];
        promedios = new double[no_alumnos];
        System.out.println();
        System.out.println("Configuración realizada correctamente.");
    }

    private static void datos() {
        System.out.println("========================================\n" +
                "      TERCER EXAMEN DEPARTAMENTAL\n" +
                "========================================\n" +
                "Alumno: Paxtian Felipe Francisco Javier\n" +
                "Boleta: 2026090049\n" +
                "Grupo: 3IM10\n" +
                "Proyecto: Sistema de control de\n" +
                "          calificaciones escolares\n" +
                "========================================\n");
    }
}
