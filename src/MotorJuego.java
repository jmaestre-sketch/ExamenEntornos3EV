package src;

import java.util.ArrayList;
import java.util.List;

public class MotorJuego {
    // Definimos los estados posibles del juego con un Enum para mayor profesionalidad
    public enum EstadoJuego {
        MENU, JUGANDO, PAUSA, GAME_OVER
    }

    private EstadoJuego estadoActual;
    private List<EntidadVideojuego> entidades; // Lista donde guardaremos la nave, asteroides, etc.

    // Constructor
    public MotorJuego() {
        this.estadoActual = EstadoJuego.MENU; // El juego siempre empieza en el menú
        this.entidades = new ArrayList<>();
    }

    // --- GESTIÓN DE ESTADOS ---
    public void setEstado(EstadoJuego nuevoEstado) {
        this.estadoActual = nuevoEstado;
        System.out.println(">>> 🕹️ CAMBIO DE ESTADO: Motor pasando a [" + nuevoEstado + "]");
    }

    public EstadoJuego getEstadoActual() {
        return estadoActual;
    }

    // --- GESTIÓN DE ENTIDADES ---
    public void agregarEntidad(EntidadVideojuego entidad) {
        entidades.add(entidad);
        System.out.println("[+] " + entidad.getIcono() + " Entidad generada: " + entidad.getTipo() + " (" + entidad.getId() + ")");
    }

    public void eliminarEntidad(EntidadVideojuego entidad) {
        entidades.remove(entidad);
        System.out.println("[-] 💥 Entidad destruida/eliminada: " + entidad.getTipo() + " (" + entidad.getId() + ")");
    }

    // --- BUCLE DE JUEGO (GAME LOOP SIMULADO) ---
    // Este método se llamará continuamente para actualizar posiciones y dibujar
    public void actualizar() {
        if (estadoActual != EstadoJuego.JUGANDO) {
            System.out.println("Motor en espera... Estado actual: " + estadoActual);
            return;
        }

        System.out.println("\n--- 🔄 Actualizando fotograma (Frame) ---");
        for (EntidadVideojuego entidad : entidades) {
            // Aquí le decimos a cada objeto del juego que se dibuje en consola
            entidad.renderizar();
        }
        System.out.println("-----------------------------------------");
    }
    
    // Getter para acceder a la lista de entidades más adelante (para detectar colisiones)
    public List<EntidadVideojuego> getEntidades() {
        return entidades;
    }
}