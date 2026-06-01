package src;

public class GestorEntradas {
    
    // Procesa los comandos simulados y altera la posición o estado del jugador
    public void procesarComando(String comando, EntidadVideojuego jugador) {
        System.out.println("🎮 [INPUT] Entrada detectada: '" + comando + "' aplicada a " + jugador.getId());
        
        switch (comando.toUpperCase()) {
            case "ARRIBA":
                jugador.setY(jugador.getY() - 1);
                System.out.println("🛸 La nave se mueve hacia ARRIBA.");
                break;
            case "ABAJO":
                jugador.setY(jugador.getY() + 1);
                System.out.println("🛸 La nave se mueve hacia ABAJO.");
                break;
            case "IZQUIERDA":
                jugador.setX(jugador.getX() - 1);
                System.out.println("🛸 La nave se mueve hacia la IZQUIERDA.");
                break;
            case "DERECHA":
                jugador.setX(jugador.getX() + 1);
                System.out.println("🛸 La nave se mueve hacia la DERECHA.");
                break;
            case "RECIBIR_DANIO":
                jugador.setEnergia(jugador.getEnergia() - 20);
                System.out.println("💥 ¡ALERTA! Impacto recibido. Energía reducida.");
                break;
            default:
                System.out.println("⚠️ Comando simulado no válido.");
                break;
        }
    }
}