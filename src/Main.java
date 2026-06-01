package src;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 🚀 MOTOR ESPACIAL INTERGALÁCTICO 2D - PRUEBAS AVANZADAS ===\n");

        MotorJuego motor = new MotorJuego();
        GestorEntradas inputManager = new GestorEntradas();

        // Creamos la nave en la coordenada X=10, Y=10 (Ancho=2, Alto=2)
        EntidadVideojuego nave = new EntidadVideojuego("Alpha-Player", "NAVE", 10, 10, 2, 2, 100, "🚀");
        // Creamos un Asteroide acechando muy cerca en X=12, Y=10 (Ancho=2, Alto=2)
        EntidadVideojuego asteroide = new EntidadVideojuego("Meteor-X", "ASTEROIDE", 12, 10, 2, 2, 50, "🌑");

        motor.agregarEntidad(nave);
        motor.agregarEntidad(asteroide);
        motor.setEstado(MotorJuego.EstadoJuego.JUGANDO);
        
        // Frame 1: Todo tranquilo, no se solapan todavía
        motor.actualizar();

        // Simulación: El jugador se mueve a la DERECHA y se mete en el área del asteroide
        System.out.println("\n--- [MOVIMIENTO DEL JUGADOR] ---");
        inputManager.procesarComando("DERECHA", nave); // Cambia X de 10 a 11. Ahora se solapan.

        // Frame 2: El motor actualiza y salta la colisión matemática automáticamente
        motor.actualizar();

        // Exportamos el estado del juego usando la función premium de Quick Save
        System.out.println("\n--- 💾 [SIMULACIÓN QUICK SAVE] Exportando datos de partida ---");
        String datosPartida = motor.generarQuickSave();
        System.out.println(datosPartida);
        System.out.println("-------------------------------------------------------------\n");

        // Forzamos Game Over manual para cerrar la simulación
        motor.setEstado(MotorJuego.EstadoJuego.GAME_OVER);
    }
}