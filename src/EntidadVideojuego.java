package src;

public class EntidadVideojuego {
    // Encapsulación estricta: todos los atributos privados
    private String id;
    private String tipo; // Ej: "NAVE", "ASTEROIDE"
    private int x;
    private int y;
    private int w; // Ancho (width)
    private int h; // Alto (height)
    private int energia; // Vida de la nave o resistencia del asteroide
    private String icono; // Simula la imagen (ej: 🚀 o 🌑)

    // Constructor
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

    // --- GETTERS & SETTERS ---
    public String getId() { return id; }
    public String getTipo() { return tipo; }
    
    public int getX() { return x; }
    public void setX(int x) { this.x = x; }
    
    public int getY() { return y; }
    public void setY(int y) { this.y = y; }
    
    public int getW() { return w; }
    public int getH() { return h; }
    
    public int getEnergia() { return energia; }
    public void setEnergia(int energia) { this.energia = energia; }

    // Método para simular que se dibuja en pantalla por consola
    public void renderizar() {
        System.out.println(icono + " [" + tipo + " - " + id + "] -> Posición: (" + x + ", " + y + ") | Vida: " + energia);
    }
}