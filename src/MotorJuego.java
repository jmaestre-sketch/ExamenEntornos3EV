package src;

import java.util.ArrayList;
import java.util.List;

public class MotorJuego {
    public enum EstadoJuego {
        MENU, JUGANDO, PAUSA, GAME_OVER
    }

    private EstadoJuego estadoActual;
    private List<EntidadVideojuego> entidades;

    public MotorJuego() {
        this.estadoActual = EstadoJuego.MENU;
        this.entidades = new ArrayList<>();
    }

    public void setEstado(EstadoJuego nuevoEstado) {
        this.estadoActual = nuevoEstado;
        System.out.println(">>> 🕹️ CAMBIO DE ESTADO: Motor pasando a [" + nuevoEstado + "]");
    }

    public EstadoJuego getEstadoActual() { return estadoActual; }

    public void agregarEntidad(EntidadVideojuego entidad) {
        entidades.add(entidad);
        System.out.println("[+] " + entidad.getIcono() + " Entidad generada: " + entidad.getTipo() + " (" + entidad.getId() + ")");
    }

    public void eliminarEntidad(EntidadVideojuego entidad) {
        entidades.remove(entidad);
        System.out.println("[-] 💥 Entidad destruida/eliminada: " + entidad.getTipo() + " (" + entidad.getId() + ")");
    }

    // --- FUNCIONALIDAD AVANZADA 1: DETECTOR DE COLISIONES SIMPLE (AABB) ---
    public void verificarColisiones() {
        if (estadoActual != EstadoJuego.JUGANDO) return;

        // Comparamos todas las entidades entre sí para ver si se solapan sus cajas (x, y, w, h)
        for (int i = 0; i < entidades.size(); i++) {
            for (int j = i + 1; j < entidades.size(); j++) {
                EntidadVideojuego e1 = entidades.get(i);
                EntidadVideojuego e2 = entidades.get(j);

                // Fórmula matemática de colisión de cajas 2D
                if (e1.getX() < e2.getX() + e2.getW() &&
                    e1.getX() + e1.getW() > e2.getX() &&
                    e1.getY() < e2.getY() + e2.getH() &&
                    e1.getY() + e1.getH() > e2.getY()) {
                    
                    System.out.println("\n💥 [COLISIÓN] ¡Impacto inminente entre " + e1.getId() + " y " + e2.getId() + "!");
                    
                    // Consecuencia de negocio: Si la nave choca con un asteroide, sufre daño severo
                    if (e1.getTipo().equals("NAVE") && e2.getTipo().equals("ASTEROIDE")) {
                        e1.setEnergia(e1.getEnergia() - 40);
                        System.out.println("🚨 " + e1.getId() + " chocó con un asteroide. Energía restante: " + e1.getEnergia());
                        if (e1.getEnergia() <= 0) {
                            setEstado(EstadoJuego.GAME_OVER);
                        }
                    }
                }
            }
        }
    }

    // --- FUNCIONALIDAD AVANZADA 2: GUARDADO RÁPIDO SIMULADO (QUICK SAVE JSON) ---
    public String generarQuickSave() {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("  \"save_status\": \"SUCCESS\",\n");
        json.append("  \"game_state\": \"").append(estadoActual).append("\",\n");
        json.append("  \"entities_snapshot\": [\n");
        
        for (int i = 0; i < entidades.size(); i++) {
            EntidadVideojuego e = entidades.get(i);
            json.append("    {\n");
            json.append("      \"id\": \"").append(e.getId()).append("\",\n");
            json.append("      \"type\": \"").append(e.getTipo()).append("\",\n");
            json.append("      \"position\": {\"x\": ").append(e.getX()).append(", \"y\": ").append(e.getY()).append("},\n");
            json.append("      \"energy\": ").append(e.getEnergia()).append("\n");
            json.append("    }");
            if (i < entidades.size() - 1) json.append(",");
            json.append("\n");
        }
        json.append("  ]\n");
        json.append("}");
        return json.toString();
    }

    public void actualizar() {
        if (estadoActual != EstadoJuego.JUGANDO) {
            System.out.println("Motor en espera... Estado actual: " + estadoActual);
            return;
        }

        System.out.println("\n--- 🔄 Actualizando fotograma (Frame) ---");
        for (EntidadVideojuego entidad : entidades) {
            entidad.renderizar(); // <--- ¡AQUÍ ESTABA EL ERROR CORREGIDO!
        }
        // Ejecuta la detección automática de choques en cada frame
        verificarColisiones();
        System.out.println("-----------------------------------------");
    }
}