import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.regex.Pattern;

public class Proyecto {
    static ArrayList<registroDeTarea>listaDeTareas = new ArrayList<>();
    
    public static void main(String[] args) {

        ArrayList<String> listaDeNotificaciones = new ArrayList<>();
        
        Scanner sc = new Scanner(System.in );

        int opciones;
        boolean continuar = true;

        // diseno ╔,  ╚, ╗,  ╝, ═ ║, ╠ ╣

        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║                                              ║");
        System.out.println("║      BIENVENIDO AL SISTEMA DE GESTIÓN        ║");
        System.out.println("║                                              ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        
        do {

            System.out.println("╔══════════════════════════════════════════════╗");
            System.out.println("║                                              ║");
            System.out.println("║           Seleccione una opción :            ║");
            System.out.println("║                                              ║");
            System.out.println("╠══════════════════════════════════════════════╣");
            System.out.println("║   1. Registrar nueva tarea                   ║");
            System.out.println("║   2. Mostrar todas la tareas                 ║");
            System.out.println("║   3. Actualizar estado de una tarea          ║");
            System.out.println("║   4. Mostrar estadisticas del proyecto       ║");
            System.out.println("║   5. Ver Notificaciones                      ║");
            System.out.println("╠══════════════════════════════════════════════╣");
            System.out.println("║                 6.Salir                      ║");
            System.out.println("╚══════════════════════════════════════════════╝");

         
            try {

                System.out.print("> ");
                opciones = sc.nextInt();

            } catch (Exception e) {

                opciones = -1; // Asignamos un valor inválido 
                sc.nextLine(); 
            }

            switch (opciones) {

                case 1 :

                    registroDeTarea nueva = new registroDeTarea();
                    listaDeTareas.add(nueva);

                    String mensaje = "Nueva tarea registrada: \n " 
                   + "      " + nueva.nombreTarea + " con Prioridad " + nueva.Prioridad;

                    listaDeNotificaciones.add(mensaje);

                    System.out.println("Notificación generada y guardada en el buzón");

                    break;

                case 2:

                     if(listaDeTareas.isEmpty()){

                        System.out.println("╔══════════════════════════════════════════════════╗");
                        System.out.println("║      NO HAY TAREAS GUARDADAS EN EL SISTEMA       ║");
                        System.out.println("╚══════════════════════════════════════════════════╝");
                        
                    }else{

                        for(int i=0; i <listaDeTareas.size();i++){

                            System.out.println("Tarea #" + (i +1));
                            listaDeTareas.get(i).mostrarInformacion();
                         } 
                    }

                    break;

                case 3:

                    System.out.println("╔══════════════════════════════════════════════════╗");
                    System.out.println("║                ACTUALIZAR TAREA                  ║");
                    System.out.println("╠══════════════════════════════════════════════════╣");
                    System.out.println("║ Ingrese el ID de la tarea a buscar:              ║");
                    System.out.println("╚══════════════════════════════════════════════════╝");
                    System.out.print("> ");;
                    sc.nextLine();


                    String idBusqueda = sc.nextLine();
                    boolean encontrada = false;

                    for(int i = 0; i < listaDeTareas.size(); i++){

                        if(String.valueOf(listaDeTareas.get(i).ideunico).equals(idBusqueda)){

                            listaDeTareas.get(i).cambiarEstado();
                            encontrada = true;

                            break;
                        }
                    }

                    if(!encontrada){

                        System.out.println("No existe ninguna tarea con ese ID");
                    }

                    break;

                case 4:
                    
                    int totalTareas = listaDeTareas.size();

                    if(totalTareas==0){

                        System.out.println("No hay estadísticas a mostrar");

                    }else{

                        int cPendiente = 0;
                        int cProgreso = 0;
                        int cFinalizada = 0;
                        int cAlta = 0;
                        int cMedia = 0;
                        int cBaja = 0;
                        
                        for(registroDeTarea t : listaDeTareas){

                            if(t.estado2.equals("Pendiente")) cPendiente++;
                            else if(t.estado2.equals("En progreso")) cProgreso++;
                            else if(t.estado2.equals("Finalizada")) cFinalizada++;
                            if (t.Prioridad.equals("Alta")) cAlta++;
                            else if (t.Prioridad.equals("Media")) cMedia++;
                            else if (t.Prioridad.equals("Baja")) cBaja++;

                        }
                            System.out.println("╔══════════════════════════════════════════════╗");
                            System.out.println("║           ESTADÍSTICAS DEL PROYECTO          ║");
                            System.out.println("╠══════════════════════════════════════════════╣");
                            System.out.println("║                                              ║");
                            System.out.println("║   TOTAL DE TAREAS : " + totalTareas  + "                        ║");
                            System.out.println("║                                              ║");
                            System.out.println("╠══════════════════════════════════════════════╣");
                            System.out.println("║              ESTADO DE TAREAS                ║");
                            System.out.println("╠══════════════════════════════════════════════╣");
                            System.out.println("║       Pendientes    : " + cPendiente+ "                      ║");
                            System.out.println("║       En Progreso   : " + cProgreso+ "                      ║");
                            System.out.println("║       Finalizadas   : " + cFinalizada+ "                      ║");
                            System.out.println("║                                              ║");
                            System.out.println("╠══════════════════════════════════════════════╣");
                            System.out.println("║              PRIORIDAD DE TAREAS             ║");
                            System.out.println("╠══════════════════════════════════════════════╣");
                            System.out.println("║       Alta          : " + cAlta + "                      ║");
                            System.out.println("║       Media         : " + cMedia + "                      ║");
                            System.out.println("║       Baja          : " + cBaja + "                      ║");
                            System.out.println("║                                              ║");
                            System.out.println("╚══════════════════════════════════════════════╝");
                                                
                    }
            
                    break;

                case 5:

                    System.out.println("╔══════════════════════════════════════════════╗");

                    if(listaDeNotificaciones.isEmpty()){
                        System.out.println("║                                                ║");
                        System.out.println("║        No tienes notificaciones nuevas         ║");
                        System.out.println("║                                                ║");

                    } else {
                        
                        for(String notif : listaDeNotificaciones){

                            System.out.println("║");
                            System.out.println("║ > " + notif); 
                           
                        }
                    }

                    System.out.println("╚══════════════════════════════════════════════╝");

                    break;

                case 6 :

                    System.out.println("╔══════════════════════════════════════════════╗");
                    System.out.println("║            PROGRAMA FINALIZADO               ║");
                    System.out.println("╚══════════════════════════════════════════════╝");

                    continuar = false;

                    break;

                default:
            
                    System.out.println("╔══════════════════════════════════════════════╗");
                    System.out.println("║                    ERROR                     ║");
                    System.out.println("╠══════════════════════════════════════════════╣");
                    System.out.println("║    Por favor, ingrese solamente un número    ║");
                    System.out.println("║                 entre 1 y 6                  ║"); 
                    System.out.println("╚══════════════════════════════════════════════╝");
            
           
                break;
            }

        } while (continuar);

        }
        public static class registroDeTarea {
            String nombreTarea;
            int ideunico;
            String Persona_Resposable;
            String Prioridad;
            String estado2;
            String fechaLimite;
            int op;
            int estado;
            String inputNombre;

        Scanner sc_Registro = new Scanner(System.in, "UTF-8");

        public registroDeTarea() {

            //  GENERACIÓN DE ID -
            int NumeroAleatorio = (int)(Math.random() * 90) + 10;

            this.ideunico = NumeroAleatorio;

            System.out.println("╔══════════════════════════════════════════════╗");
            System.out.println("║       NUEVA TAREA - REGISTRO DE DATOS        ║");
            System.out.println("╠══════════════════════════════════════════════╣");
            System.out.println("║              ID ASIGNADO: " + this.ideunico + "                 ║");
            System.out.println("╚══════════════════════════════════════════════╝");

            // Validación
            while (true) {

                System.out.println("╔══════════════════════════════════════════════╗");
                System.out.println("║      REGISTRO DE NUEVA TAREA - TÍTULO        ║");
                System.out.println("╠══════════════════════════════════════════════╣");
                System.out.println("║   Ingrese un nombre breve para la tarea:     ║");
                System.out.println("╚══════════════════════════════════════════════╝");
                System.out.print("> ");

                this.nombreTarea = sc_Registro.nextLine();

                if (!this.nombreTarea.trim().isEmpty()) {   //Validar si esta vacio trimp, metodo para reconocer espacios en blanco y el empty para verificar si esta vacio 
                   
                    break; 

                }
                
                 System.out.println("╔══════════════════════════════════════════════╗");
                System.out.println("║    ERROR: EL TÍTULO NO PUEDE ESTAR VACÍO      ║");
                System.out.println("╚═══════════════════════════════════════════════╝");
            }

    
            while (true) {

                System.out.println("╔══════════════════════════════════════════════╗");
                System.out.println("║    REGISTRO DE RESPONSABLE - SOLO LETRAS     ║");
                System.out.println("╠══════════════════════════════════════════════╣");
                System.out.println("║   Ingrese el nombre de la persona a cargo:   ║");
                System.out.println("╚══════════════════════════════════════════════╝");
                System.out.print("> ");

                this.inputNombre = sc_Registro.nextLine();

            
                if (!Pattern.matches("^[\\p{L}\\s]+$", inputNombre)) { //si el texto tiene algo que NO sea letra o espacio aparece el mensaje "

                    System.out.println("╔══════════════════════════════════════════════╗");
                    System.out.println("║        ERROR: CARACTERES INVÁLIDOS           ║");
                    System.out.println("╠══════════════════════════════════════════════╣");
                    System.out.println("║     Solo se permiten letras y espacios.      ║");
                    System.out.println("╚══════════════════════════════════════════════╝");

                    continue; 
                }

                //Revisa toda la lista sio existe  alguien con el mismo nombre sin importar mayúsculas marca que SÍ EXISTE
                boolean existe = false;

                for (registroDeTarea tarea : listaDeTareas) {

                    if (tarea.Persona_Resposable != null && tarea.Persona_Resposable.equalsIgnoreCase(inputNombre.trim())) {

                        existe = true;
                        
                        break; 
                    }
                }

                if (existe) {
                    System.out.println("╔══════════════════════════════════════════════╗");
                    System.out.println("║    ERROR: EL RESPONSABLE YA ESTÁ REGISTRADO  ║");
                    System.out.println("╠══════════════════════════════════════════════╣");
                    System.out.println("║ El nombre ingresado ya tiene tarea asignada  ║");
                    System.out.println("╚══════════════════════════════════════════════╝");
                } else {
                    this.Persona_Resposable = inputNombre;
                    break; 
                }
        }
                
            
            while (true) {

                System.out.println("╔══════════════════════════════════════════════╗");
                System.out.println("║     REGISTRO DE FECHA LÍMITE (dd/mm/yyyy)    ║");
                System.out.println("╚══════════════════════════════════════════════╝");
                System.out.print("> ");

                String fechaTexto = sc_Registro.nextLine();

                if (!fechaTexto.matches("\\d{2}/\\d{2}/\\d{4}")) {

                    System.out.println("ERROR: El formato debe ser exactamente dd/mm/yyyy (ej: 25/12/2025)");

                    continue; // VUELVE a pedir

                }

                // 2. Separa el texto en 3 
                String[] partes = fechaTexto.split("/");

                int dia = Integer.parseInt(partes[0]);
                int mes = Integer.parseInt(partes[1]);
                int anio = Integer.parseInt(partes[2]);

                // 3. Valida
                if (mes < 1 || mes > 12) {

                    System.out.println(" ERROR: El mes debe ser entre 01 y 12.");

                    continue;
                }
                
                if (anio < 2025 || anio > 2100) { 

                    System.out.println(" ERROR: El año debe ser actual o futuro (2025-2100).");

                    continue;
                }

                
                int diasMaximos = 0;

                switch (mes) {

                    case 1: case 3: case 5: case 7: case 8: case 10: case 12:

                        diasMaximos = 31;

                        break;
                        
                    case 4: case 6: case 9: case 11:

                        diasMaximos = 30;

                        break;

                    case 2:
                        
                        if ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)) {

                            diasMaximos = 29;

                        } else {

                            diasMaximos = 28;
                        }
                        break;
                }

                if (dia < 1 || dia > diasMaximos) {

                    System.out.println("╔══════════════════════════════════════════════╗");
                    System.out.println("║         ERROR DE LÓGICA EN LA FECHA          ║");
                    System.out.println("╠══════════════════════════════════════════════╣");
                    System.out.println("║ El mes " + mes + " solo tiene " + diasMaximos + " días.              ║");
                    System.out.println("║ (Usted ingresó el día " + dia + ")                       ║");
                    System.out.println("╚══════════════════════════════════════════════╝");

                } else {
                    
                    this.fechaLimite = fechaTexto;

                    break;
                }
            }

           
            boolean entradaValida = false;

            while (!entradaValida) {

                System.out.println("╔══════════════════════════════════════════════╗");
                System.out.println("║    ¿Cual es el estado actual de la tarea?    ║");
                System.out.println("╠══════════════════════════════════════════════╣");
                System.out.println("║                1. Pendiente                  ║");
                System.out.println("║                2. En progreso                ║");
                System.out.println("║                3. Finalizada                 ║");
                System.out.println("╚══════════════════════════════════════════════╝");
                System.out.print("> ");

                try {

                    this.estado = sc_Registro.nextInt();

                    if (this.estado >= 1 && this.estado <= 3) {

                        entradaValida = true;

                    } else {

                    System.out.println("╔══════════════════════════════════════════════╗");
                    System.out.println("║       ERROR: OPCIÓN FUERA DE RANGO (1-3)     ║");
                    System.out.println("╠══════════════════════════════════════════════╣");
                    System.out.println("║ El número ingresado no existe elija 1, 2 o 3 ║");
                    System.out.println("╚══════════════════════════════════════════════╝");
                    }

                } catch (InputMismatchException e) {

                    System.out.println("╔══════════════════════════════════════════════╗");
                    System.out.println("║       ERROR: TIPO DE DATO INCORRECTO         ║");
                    System.out.println("╠══════════════════════════════════════════════╣");
                    System.out.println("║     No se permiten letras ni símbolo         ║");
                    System.out.println("║    Ingrese únicamente un NÚMERO entero       ║");
                    System.out.println("╚══════════════════════════════════════════════╝");

                    sc_Registro.next(); 
                }
            }
            

            switch (estado) {

                case 1: this.estado2 = "Pendiente"; break;
                case 2: this.estado2 = "En progreso"; break;
                case 3: this.estado2 = "Finalizada"; break;
            }

            System.out.println("╔══════════════════════════════════════════════╗");
            System.out.println("      Estado establecido: " + this.estado2);
            System.out.println("╚══════════════════════════════════════════════╝");

            entradaValida = false; 

            while (!entradaValida) {

                System.out.println("╔══════════════════════════════════════════════╗");
                System.out.println("║            Seleccione la Prioridad           ║");
                System.out.println("╠══════════════════════════════════════════════╣");
                System.out.println("║                 1. Alta                      ║");
                System.out.println("║                 2. Media                     ║");
                System.out.println("║                 3. Baja                      ║");
                System.out.println("╚══════════════════════════════════════════════╝");
                System.out.print("> Opción: ");

                try {

                    this.op = sc_Registro.nextInt();

                    if (this.op >= 1 && this.op <= 3) {

                        entradaValida = true;

                    } else {
                        
                        System.out.println("╔══════════════════════════════════════════════╗");
                        System.out.println("║    ERROR: OPCIÓN FUERA DE RANGO (1-3)        ║");
                        System.out.println("╠══════════════════════════════════════════════╣");
                        System.out.println("║    Por favor, elija una opción válida:       ║");
                        System.out.println("║                  1, 2 o 3                    ║");
                        System.out.println("╚══════════════════════════════════════════════╝");
                            }

                } catch (InputMismatchException e) {
                    
                            System.out.println("╔══════════════════════════════════════════════╗");
                            System.out.println("║      ERROR: TIPO DE DATO INCORRECTO          ║");
                            System.out.println("╠══════════════════════════════════════════════╣");
                            System.out.println("║Debe ingresar un NÚMERO, no letras ni símbolos║");
                            System.out.println("║            Inténtelo de nuevo.               ║");
                            System.out.println("╚══════════════════════════════════════════════╝");
                            sc_Registro.next(); 
                }
            }
            sc_Registro.nextLine(); 

            switch (op) {

                case 1: this.Prioridad = "Alta"; break;
                case 2: this.Prioridad = "Media"; break;
                case 3: this.Prioridad = "Baja"; break;

            }

            System.out.println("╔══════════════════════════════════════════════╗");
            System.out.println("       Prioridad establecida:"  + this.Prioridad);
            System.out.println("╚══════════════════════════════════════════════╝");
            
        }
        

        void mostrarInformacion() {

            String linea = "════════════════════════════════════════════";
            System.out.println("╔" + linea + "╗");
            System.out.println("║             DETALLE DE TAREA                ║");
            System.out.println("╠" + linea + "╣");
            // %-20s alinea el texto a la izquierda en un espacio de 20 caracteres
            System.out.printf("║ %-18s : %-25s ║\n", "ID", this.ideunico);
            System.out.printf("║ %-18s : %-25s ║\n", "NOMBRE", limitarTexto(this.nombreTarea));
            System.out.printf("║ %-18s : %-25s ║\n", "RESPONSABLE", limitarTexto(this.Persona_Resposable));
            System.out.printf("║ %-18s : %-25s ║\n", "ESTADO", this.estado2);
            System.out.printf("║ %-18s : %-25s ║\n", "PRIORIDAD", this.Prioridad);
            System.out.printf("║ %-18s : %-25s ║\n", "FECHA LIMITE", this.fechaLimite);
            System.out.println("╚" + linea + "╝");
        }
        
        // texto no rompa la caja si es muy largo
        private String limitarTexto(String texto) {

            if (texto != null && texto.length() > 23) {

                return texto.substring(0, 20) + "...";
            }
            return texto;
        }

        public void cambiarEstado() {
           
            System.out.println("╔══════════════════════════════════════════════════╗");
            System.out.println("║               ACTUALIZANDO ESTADO                ║");
            System.out.println("╠══════════════════════════════════════════════════╣");
            
    
            System.out.printf("║ Tarea: %-41s ║\n", limitarTexto(this.nombreTarea));
            System.out.printf("║ Estado Actual: %-33s ║\n", this.estado2);
            System.out.println("╚══════════════════════════════════════════════════╝");

            boolean entradaValida = false;
            int Nuevoestado = 0;

            while (!entradaValida) {
               
                System.out.println("╔══════════════════════════════════════════════════╗");
                System.out.println("║           SELECCIONE EL NUEVO ESTADO             ║");
                System.out.println("╠══════════════════════════════════════════════════╣");
                System.out.println("║           1. Pendiente                           ║");
                System.out.println("║           2. En progreso                         ║");
                System.out.println("║           3. Finalizada                          ║");
                System.out.println("╚══════════════════════════════════════════════════╝");
                System.out.print("> ");

                try {
                    Nuevoestado = sc_Registro.nextInt();
                    
                    if (Nuevoestado >= 1 && Nuevoestado <= 3) {

                        entradaValida = true;

                    } else {

                        System.out.println("╔══════════════════════════════════════════════════╗");
                        System.out.println("║        ERROR: OPCIÓN INVÁLIDA (1-3)              ║");
                        System.out.println("╠══════════════════════════════════════════════════╣");
                        System.out.println("║     El número ingresado no está en el menú.      ║");
                        System.out.println("╚══════════════════════════════════════════════════╝");
                    }
                } catch (InputMismatchException e) {
     
                    System.out.println("╔══════════════════════════════════════════════════╗");
                    System.out.println("║        ERROR: TIPO DE DATO INCORRECTO            ║");
                    System.out.println("╠══════════════════════════════════════════════════╣");
                    System.out.println("║         Ingrese solo números enteros.            ║");
                    System.out.println("╚══════════════════════════════════════════════════╝");
                    sc_Registro.next(); // Limpiar basura
                }
            }
            sc_Registro.nextLine();

            switch (Nuevoestado) {

                case 1: this.estado2 = "Pendiente"; break;
                case 2: this.estado2 = "En progreso"; break;
                case 3: this.estado2 = "Finalizada"; break;
            }
            

            System.out.println("╔══════════════════════════════════════════════════╗");
            System.out.printf("║    Estado actualizado a: %-25s ║\n", this.estado2);
            System.out.println("╚══════════════════════════════════════════════════╝");
        }
    }
}

