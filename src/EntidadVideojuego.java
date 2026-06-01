package src;

public class EntidadVideojuego {
    // Atributos privados (Encapsulación estricta exigida por el profesor)
    private String id;
    private String tipo; // "NAVE" o "ASTEROIDE"
    private int x;
    private int y;
    private int w; // Ancho (Width)
    private int h; // Alto (Height)
    private int energia;
    private String icono; // Emoji para el renderizado

    // Constructor completo
    public EntidadVideojuego(String id, String tipo, int x, int y, int w, int h, int energia, String icono) {
        this.id = id;
        this.tipo = tipo;
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.energia = energia;
        this.icono = icono;
    }

    // --- MÉTODO DE DIBUJO SIMULADO ---
    public void renderizar() {
        System.out.println("  " + icono + " [" + id + "] Posición: (" + x + ", " + y + ") | Energía: " + energia + " HP");
    }

    // --- GETTERS (Para que MotorJuego pueda leer las variables) ---
    public String getId() {
        return id;
    }

    public String getTipo() {
        return tipo;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getW() {
        return w;
    }

    public int getH() {
        return h;
    }

    public int getEnergia() {
        return energia;
    }

    public String getIcono() {
        return icono;
    }

    // --- SETTERS (Para que GestorEntradas y el Motor puedan modificar los valores) ---
    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setEnergia(int energia) {
        // Evitamos que la energía baje de 0
        this.energia = Math.max(0, energia);
    }
}