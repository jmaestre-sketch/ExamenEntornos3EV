package src;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 🚀 INICIANDO SIMULACIÓN DEL MOTOR ESPACIAL 2D ===\n");

        // 1. Inicializar el motor y el gestor de entradas
        MotorJuego motor = new MotorJuego();
        GestorEntradas inputManager = new GestorEntradas();

        // 2. Crear entidades base (Nave del jugador y un Asteroide enemigo)
        // Parámetros: id, tipo, x, y, ancho, alto, energía, icono
        EntidadVideojuego naveJugador = new EntidadVideojuego("Player1", "NAVE", 10, 10, 2, 2, 100, "🚀");
        EntidadVideojuego asteroide = new EntidadVideojuego("Ast-04", "ASTEROIDE", 10, 12, 3, 3, 40, "🌑");

        // 3. Registrar las entidades en el motor
        motor.agregarEntidad(naveJugador);
        motor.agregarEntidad(asteroide);

        // 4. Cambiar estado a JUGANDO e iniciar Game Loop simulado
        motor.setEstado(MotorJuego.EstadoJuego.JUGANDO);
        motor.actualizar(); // Primer frame

        // 5. Simular entradas de control del usuario
        System.out.println("\n--- [Simulación: Usuario presiona controles] ---");
        inputManager.procesarComando("DERECHA", naveJugador);
        inputManager.procesarComando("RECIBIR_DANIO", naveJugador);
        
        // 6. Actualizar el juego para ver los cambios reflejados
        motor.actualizar(); // Segundo frame

        // 7. Forzar el fin de la partida (Game Over)
        System.out.println("\n--- [Simulación: Fin de la partida] ---");
        motor.setEstado(MotorJuego.EstadoJuego.GAME_OVER);
        motor.actualizar();
    }
}