package consola;
import java.util.InputMismatchException;
import java.util.Scanner;
import content.AvisoApoyo;
public class MenuConsola {
    public void mostrarMenu() {
        System.out.println("---------------------------------------------------");
        System.out.println("Bienvenido a Serena");
        AvisoApoyo aviso = new AvisoApoyo();
        System.out.println("--------------------------------------------------");
        System.out.println(aviso.disclaimer());
        System.out.println("--------------------------------------------------");
        System.out.println("Menu:");
        System.out.println("1. Mensajes de validación y calma");
        System.out.println("2. Bruxismo y respiración");
        System.out.println("3. Vertedero mental");
        System.out.println("4. Seguimiento del ciclo menstrual/SOP");
        System.out.println("5. Parálisis del sueño/Modo emergencia");
        System.out.println("6. Salir");
        System.out.println("");
    }
    public void leerOpcion(Scanner scanner) {
        int opcion = 0;    
        do{
            mostrarMenu();
            try{
                System.out.print("Elige una opción: ");
                opcion = scanner.nextInt();
                System.out.println("");
                System.out.println("Has seleccionado la opción: " + opcion);
                System.out.println("");
                ejecutarOpcion(opcion);
                scanner.nextLine(); // Limpiar el buffer de entrada
            if (opcion<1 || opcion>6) {
                System.out.println("Número de opción inválido. Por favor, elige un número entre 1 y 6.");
                System.out.println("");
            }
            }catch(InputMismatchException e){
                System.out.println("");
                System.out.println("Entrada inválida. Por favor, ingresa un número.");
                System.out.println("");
                scanner.nextLine(); // Limpiar el buffer de entrada
            }
        }while(opcion !=6);
        scanner.close();
    }
    public void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                System.out.println("");
                System.out.println("Mensajes de validación y calma.");
                System.out.println("");
                System.out.println("Recuerda que está bien sentir lo que sientes.");
                System.out.println("");
                System.out.println("Eres valiente por enfrentar tus emociones.");
                System.out.println("");
                System.out.println("Tómate un momento para respirar profundamente.");
                System.out.println("");
                System.out.println("No estás solo/a, hay personas que se preocupan por ti.");
                System.out.println("");
                System.out.println("Permítete sentir y procesar tus emociones sin juzgarte.");
                System.out.println("");
                break;
            case 2:
                System.out.println("");
                System.out.println("Bruxismo y respiración.");
                System.out.println("");
                System.out.println("El bruxismo es el hábito involuntario de apretar o rechinar los dientes, a menudo relacionado con el estrés y la ansiedad.");
                System.out.println("");
                System.out.println("Para aliviar el bruxismo, puedes practicar técnicas de relajación y respiración profunda.");
                System.out.println("");
                System.out.println("Intenta hacer ejercicios de respiración diafragmática: Inhala profundamente por la nariz, dejando que tu abdomen se expanda, y exhala lentamente por la boca.");
                System.out.println("");
                System.out.println("También puedes masajear suavemente los músculos de la mandíbula y el cuello para liberar la tensión acumulada.");
                System.out.println("");
                System.out.println("Si el bruxismo persiste o causa dolor, considera consultar a un dentista o profesional de la salud para obtener orientación adicional.");
                System.out.println("");
                break;
            case 3:
                System.out.println("Vertedero mental.");
                System.out.println("");
                System.out.println("El vertedero mental es una técnica que consiste en liberar pensamientos, preocupaciones y emociones acumuladas para reducir el estrés y la ansiedad.");
                System.out.println("");
                System.out.println("Puedes practicar el vertedero mental escribiendo tus pensamientos en un diario o en una hoja de papel, permitiéndote expresarte sin juzgarte.");
                System.out.println("");
                System.out.println("Otra opción es hablar con alguien de confianza sobre lo que te preocupa, permitiéndote desahogarte y recibir apoyo emocional.");
                System.out.println("");
                System.out.println("Recuerda que el vertedero mental es una herramienta para ayudarte a procesar tus emociones y pensamientos, y no reemplaza la atención profesional si es necesaria.");
                System.out.println("");
                break;
            case 4:
                System.out.println("Seguimiento del ciclo menstrual/SOP. Aquí puedes encontrar información y herramientas para seguir tu ciclo menstrual o manejar el síndrome del ovario poliquístico.");
                System.out.println("");
                System.out.println("Puedes llevar un registro de tus síntomas, cambios hormonales y patrones de ovulación para comprender mejor tu cuerpo y tu salud reproductiva.");
                System.out.println(""); 
                break;
            case 5:
                System.out.println("Parálisis del sueño/Modo emergencia. Aquí puedes encontrar información y técnicas para manejar la parálisis del sueño o situaciones de emergencia.");
                System.out.println("");
                System.out.println("Si experimentas parálisis del sueño con frecuencia, es importante consultar con un profesional de la salud para obtener orientación y tratamiento adecuado.");
                System.out.println("");
                break;
            case 6:
                System.out.println("Se está cerrando la aplicación. Cuídate y ve a descansar.");
                System.out.println("");
                break;
        }
    }
}