package com.mycompany.juegomemoria;

// Clase Jugador (Parte 1). Si un companero ya hizo la suya, usen esa,
// pero que tenga estos mismos metodos: la ventana de historial los usa.
public class Jugador {

    private String usuario;
    private String contrasena;
    private int partidasJugadas;
    private int partidasGanadas;

    public Jugador(String usuario, String contrasena) {
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.partidasJugadas = 0;
        this.partidasGanadas = 0;
    }

    // Porcentaje de victorias. Si no ha jugado, devuelve 0 para no dividir entre cero.
    public double calcularPorcentaje() {
        if (partidasJugadas == 0) {
            return 0;
        }
        return (partidasGanadas * 100.0) / partidasJugadas;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public int getPartidasJugadas() {
        return partidasJugadas;
    }

    public void setPartidasJugadas(int partidasJugadas) {
        this.partidasJugadas = partidasJugadas;
    }

    public int getPartidasGanadas() {
        return partidasGanadas;
    }

    public void setPartidasGanadas(int partidasGanadas) {
        this.partidasGanadas = partidasGanadas;
    }

    @Override
    public String toString() {
        return usuario + " - Jugadas: " + partidasJugadas
                + ", Ganadas: " + partidasGanadas
                + ", Porcentaje: " + String.format("%.1f", calcularPorcentaje()) + " %";
    }
}
