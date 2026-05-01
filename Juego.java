import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

/**
 * Clase Juego - Gestiona la lógica completa de LoboGAME
 *
 * TODO 1: Declara atributos
 *         - jugadores (ArrayList<Jugador>)
 *         - turnoActual (int) - comienza en 1
 *         - fase (String) - "NOCHE", "DÍA", "FIN"
 *         - random (Random)
 *         - lobo (Jugador) - referencia al lobo
 */
public class Juego {

    // TODO 1: Aquí van los atributos

    /**
     * TODO 2: Constructor
     *         Inicializa:
     *         - jugadores = new ArrayList<>()
     *         - turnoActual = 1
     *         - fase = "NOCHE"
     *         - random = new Random()
     *         - lobo = null (se asigna en asignarRoles())
     */

    /**
     * TODO 3: Método agregarJugador(String nombre)
     *         - Crea nuevo Jugador(nombre)
     *         - Agrega a ArrayList jugadores
     *         - Imprime "✅ Jugador {nombre} unido"
     */

    /**
     * TODO 4: Método asignarRoles()
     *         1. Valida: if (jugadores.size() < 3) → error y return
     *         2. Elige índice aleatorio: random.nextInt(jugadores.size())
     *         3. Recorre jugadores:
     *            - Si índice == lobo predeterminado:
     *              Asigna Rol.LOBO
     *              Guarda en this.lobo
     *            - Sino: Asigna Rol.ALDEANO
     *         4. Imprime "✅ Roles asignados secretamente"
     *
     *         Pseudocódigo:
     *         if (jugadores.size() < 3) {
     *             System.out.println("❌ Se necesitan al menos 3 jugadores");
     *             return;
     *         }
     *         int indiceLoboPredeterminado = random.nextInt(jugadores.size());
     *         for (int i = 0; i < jugadores.size(); i++) {
     *             if (i == indiceLoboPredeterminado) {
     *                 jugadores.get(i).asignarRol(Rol.LOBO);
     *                 this.lobo = jugadores.get(i);
     *             } else {
     *                 jugadores.get(i).asignarRol(Rol.ALDEANO);
     *             }
     *         }
     *         System.out.println("✅ Roles asignados secretamente");
     */

    /**
     * TODO 5: Método turnoNoche(Scanner scanner)
     *         1. Imprime: "🌙 === TURNO " + turnoActual + " - NOCHE ==="
     *         2. Imprime: "🐺 El lobo despierta en secreto..."
     *         3. Imprime: "Eres el LOBO, " + lobo.getNombre()
     *         4. Imprime: "Aldeanos disponibles:"
     *         5. Recorre jugadores y lista aldeanos vivos:
     *            - Si isVivo() && Rol.ALDEANO:
     *              Imprime su nombre
     *         6. Pide: System.out.print("¿A quién quieres matar? ")
     *         7. Lee nombre de scanner
     *         8. Busca ese jugador:
     *            if (existe && isVivo() && Rol.ALDEANO):
     *              Llama jugador.morir()
     *              Imprime: "💀 {nombre} fue asesinado"
     *              Guarda nombre para mostrar en día
     *            else:
     *              Imprime error
     */

    /**
     * TODO 6: Método turnoDía(Scanner scanner)
     *         1. Imprime: "☀️ === TURNO " + turnoActual + " - DÍA ==="
     *         2. Si hay muerto de noche:
     *              Imprime: "💀 {nombre} fue asesinado. Era ALDEANO"
     *            Sino:
     *              Imprime: "🙏 La aldea despierta en paz"
     *         3. Llama mostrarJugadoresVivos()
     *         4. Llama votarJugador(scanner)
     *         5. Cuenta votos y expulsa al más votado
     *         6. Imprime: "❌ {expulsado} fue expulsado. Era {rol}"
     */

    /**
     * TODO 7: Método votarJugador(Scanner scanner)
     *         1. Crea un HashMap para contar votos (o array de votos)
     *         2. Para cada jugador vivo:
     *              Imprime: "{nombre}, ¿a quién votas? "
     *              Lee nombre votado
     *              Busca ese jugador:
     *                if (existe && isVivo()):
     *                  Suma voto
     *                  Imprime: "{nombre} vota por {votado}"
     *         3. Encuentra el más votado
     *         4. Si empate: expulsa al primero del empate
     *         5. Llama jugadorMasVotado.morir()
     *         6. Retorna el jugador expulsado
     *
     *         Nota: Esto es complejo, puedes usar HashMap o Arrays simples
     */

    /**
     * TODO 8: Método verificarGanador()
     *         Retorna String: "LOBOS", "ALDEANOS", o null si sigue
     *
     *         Lógica:
     *         1. Cuenta lobos vivos y aldeanos vivos
     *         2. if (no hay lobos vivos): return "ALDEANOS"
     *         3. if (lobos >= aldeanos): return "LOBOS"
     *         4. else: return null (sigue el juego)
     */

    /**
     * TODO 9: Método mostrarJugadoresVivos()
     *         Imprime "👥 Jugadores vivos:"
     *         Recorre jugadores:
     *         - Si isVivo(): imprime "  - {nombre}"
     */

    /**
     * TODO 10: Método mostrarTodosConRoles()
     *          Imprime "🎭 === ROLES FINALES ==="
     *          Recorre todos:
     *          Imprime "  - {nombre}: {rol}"
     */

    /**
     * TODO 11: Método verJugadores()
     *          Imprime "👥 === JUGADORES REGISTRADOS ==="
     *          Recorre:
     *          Imprime "  - {nombre}"
     */

    /**
     * TODO 12: Getters
     *          - getJugadores() retorna jugadores
     *          - getTurnoActual() retorna turnoActual
     *          - getFase() retorna fase
     */

    /**
     * TODO 13: Setter para fase
     *          - setFase(String nuevaFase)
     */

    /**
     * TODO 14: Incrementar turno
     *          - avanzarTurno() → turnoActual++
     */
}
