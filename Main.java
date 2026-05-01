import java.util.Scanner;

/**
 * Clase Main - Menú principal de LoboGAME
 *
 * TODO: Implementa menú interactivo con las siguientes opciones:
 *       1. Crear jugador
 *       2. Ver jugadores
 *       3. Iniciar juego
 *       4. Salir
 */
public class Main {

    public static void main(String[] args) {
        // TODO 1: Crea instancia de Juego
        Juego juego = null;  // TODO: reemplaza por new Juego()

        // TODO 2: Crea Scanner
        Scanner scanner = null;  // TODO: reemplaza por new Scanner(System.in)

        // TODO 3: Variable booleana para controlar menú
        boolean salir = false;

        // TODO 4: Bucle while (!salir)
        // Imprime:
        // 🐺 === LoboGAME ===
        // 1. Crear jugador
        // 2. Ver jugadores
        // 3. Iniciar juego
        // 4. Salir
        // Elige:

        // TODO 5: Switch case para opciones

        // Caso 1: Crear jugador
        //   Pide nombre
        //   Llama juego.agregarJugador(nombre)

        // Caso 2: Ver jugadores
        //   Llama juego.verJugadores()

        // Caso 3: Iniciar juego
        //   Llama juego.asignarRoles()
        //   Loop de turnos:
        //     while (!juego.getFase().equals("FIN"))
        //       juego.turnoNoche(scanner)
        //       if (juego.verificarGanador() != null): juego.setFase("FIN")
        //       juego.turnoDía(scanner)
        //       if (juego.verificarGanador() != null): juego.setFase("FIN")
        //       juego.avanzarTurno()
        //   Muestra ganador
        //   Llama juego.mostrarTodosConRoles()

        // Caso 4: Salir
        //   salir = true
        //   Imprime: "👋 ¡Que disfrutes LoboGAME!"

        // Default: "❌ Opción no válida"

        // TODO 6: Try-catch para NumberFormatException

        // TODO 7: Cierra Scanner al final

        System.out.println("Implementa el menú aquí siguiendo los TODOs");
    }
}
