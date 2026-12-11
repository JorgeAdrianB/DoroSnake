
package dorosnake;

import processing.core.PApplet;
import processing.core.PVector;
import java.util.ArrayList;

public class DoroSnake extends PApplet {

    final int TAM = 20;
    final int COLUMNAS = 30;
    final int FILAS = 20;

    final int INICIO_X = 50;
    final int INICIO_Y = 85;

    ArrayList<PVector> serpiente;

    PVector comida;

    int direccionX = 1;
    int direccionY = 0;

    int siguienteX = 1;
    int siguienteY = 0;

    int puntos = 0;
    int velocidad = 120;

    int ultimoMovimiento = 0;

    boolean iniciado = false;
    boolean terminado = false;

    public static void main(String[] args) {
        PApplet.main("dorosnake.DoroSnake");
    }

    @Override
    public void settings() {
        size(700, 500);
    }

    @Override
    public void setup() {
        surface.setTitle("Doro Snake");
        iniciarJuego();
    }

    void iniciarJuego() {

        serpiente = new ArrayList<PVector>();

        serpiente.add(new PVector(15, 10));
        serpiente.add(new PVector(14, 10));
        serpiente.add(new PVector(13, 10));

        direccionX = 1;
        direccionY = 0;

        siguienteX = 1;
        siguienteY = 0;

        puntos = 0;
        terminado = false;
        iniciado = false;

        generarComida();

        ultimoMovimiento = millis();
    }

    void generarComida() {

        boolean ocupado;

        do {
            ocupado = false;

            comida = new PVector(
                (int) random(COLUMNAS),
                (int) random(FILAS)
            );

            for (PVector parte : serpiente) {
                if (parte.x == comida.x &&
                    parte.y == comida.y) {
                    ocupado = true;
                    break;
                }
            }

        } while (ocupado);
    }

    @Override
    public void draw() {

        background(20, 25, 40);

        dibujarInterfaz();
        dibujarTablero();
        dibujarComida();
        dibujarSerpiente();

        if (!iniciado && !terminado) {
            pantallaInicio();
        }

        if (iniciado && !terminado) {

            if (millis() - ultimoMovimiento >= velocidad) {
                moverSerpiente();
                ultimoMovimiento = millis();
            }
        }

        if (terminado) {
            pantallaGameOver();
        }
    }

    void dibujarInterfaz() {

        fill(255);
        textAlign(CENTER);
        textSize(30);
        text("DORO SNAKE", width / 2, 40);

        textSize(18);
        textAlign(LEFT);
        fill(100, 255, 150);
        text("Puntos: " + puntos, 55, 65);
    }

    void dibujarTablero() {

        stroke(45, 55, 75);
        strokeWeight(1);

        fill(30, 38, 55);

        rect(
            INICIO_X,
            INICIO_Y,
            COLUMNAS * TAM,
            FILAS * TAM
        );

        for (int x = 0; x <= COLUMNAS; x++) {
            line(
                INICIO_X + x * TAM,
                INICIO_Y,
                INICIO_X + x * TAM,
                INICIO_Y + FILAS * TAM
            );
        }

        for (int y = 0; y <= FILAS; y++) {
            line(
                INICIO_X,
                INICIO_Y + y * TAM,
                INICIO_X + COLUMNAS * TAM,
                INICIO_Y + y * TAM
            );
        }

        noStroke();
    }

    
void dibujarComida() {

    float x = INICIO_X + comida.x * TAM;
    float y = INICIO_Y + comida.y * TAM;

    // Cuerpo de la naranja
    fill(255, 145, 25);
    ellipse(x + 10, y + 11, 16, 16);

    // Brillo de la naranja
    fill(255, 190, 70);
    ellipse(x + 7, y + 8, 5, 5);

    // Hojas verdes
    fill(70, 180, 80);
    ellipse(x + 12, y + 3, 6, 4);

    // Pequeño tallo
    stroke(100, 70, 30);
    strokeWeight(2);
    line(x + 10, y + 4, x + 10, y + 7);

    noStroke();
}

    

void dibujarSerpiente() {

    for (int i = serpiente.size() - 1; i >= 0; i--) {

        PVector parte = serpiente.get(i);

        float x = INICIO_X + parte.x * TAM;
        float y = INICIO_Y + parte.y * TAM;

        if (i == 0) {

            // Cabello rosa de Doro
            fill(245, 135, 190);

            ellipse(x + 5, y + 5, 10, 10);
            ellipse(x + 14, y + 5, 10, 10);

            // Mechones superiores
            ellipse(x + 4, y + 2, 6, 8);
            ellipse(x + 11, y + 1, 7, 9);
            ellipse(x + 17, y + 3, 6, 8);

            // Cabeza blanca
            fill(255);
            ellipse(x + 10, y + 11, 20, 18);

            // Flequillo rosa
            fill(245, 135, 190);
            ellipse(x + 6, y + 5, 9, 7);
            ellipse(x + 13, y + 5, 10, 7);

            // Ojos
            fill(35);
            ellipse(x + 6, y + 11, 3, 4);
            ellipse(x + 14, y + 11, 3, 4);

            // Mejillas
            fill(255, 170, 190);
            ellipse(x + 4, y + 15, 3, 2);
            ellipse(x + 16, y + 15, 3, 2);

            // Boca
            fill(50);
            ellipse(x + 10, y + 16, 3, 2);

        } else {

            // Cuerpo blanco de Doro
            fill(255);
            rect(x + 2, y + 2, 16, 16, 7);

            // Detalles rosados
            fill(245, 135, 190);
            ellipse(x + 10, y + 5, 5, 3);
        }
    }
}


    void moverSerpiente() {

        direccionX = siguienteX;
        direccionY = siguienteY;

        PVector cabeza = serpiente.get(0);

        int nuevaX = (int) cabeza.x + direccionX;
        int nuevaY = (int) cabeza.y + direccionY;

        // Comprobar paredes

        if (nuevaX < 0 || nuevaX >= COLUMNAS ||
            nuevaY < 0 || nuevaY >= FILAS) {

            terminarJuego();
            return;
        }

        // Comprobar comida

        boolean comer = (
            nuevaX == comida.x &&
            nuevaY == comida.y
        );

        // Comprobar colisión con el cuerpo

        int limite = serpiente.size();

        if (!comer) {
            limite--;
        }

        for (int i = 0; i < limite; i++) {

            PVector parte = serpiente.get(i);

            if (parte.x == nuevaX &&
                parte.y == nuevaY) {

                terminarJuego();
                return;
            }
        }

        serpiente.add(0, new PVector(nuevaX, nuevaY));

        if (comer) {

            puntos += 10;
            generarComida();

        } else {

            serpiente.remove(serpiente.size() - 1);
        }
    }

    void terminarJuego() {
        terminado = true;
        iniciado = false;
    }

   void pantallaInicio() {
    background(25, 24, 40);

    // Título
    fill(255, 190, 220);
    textAlign(CENTER);
    textSize(48);
    text("DORO SNAKE", width / 2, 100);

    // Subtítulo
    fill(255);
    textSize(17);
    text("¡Ayuda a Doro a conseguir sus naranjas!", width / 2, 140);

    // Doro en la pantalla de inicio
dibujarDoroInicio(width / 2 - 30, 185);

    // Instrucciones
    fill(255);
    textSize(20);
    text("CONTROLES", width / 2, 325);

    textSize(16);
    text("Flechas del teclado: mover a Doro", width / 2, 355);
    text("ESPACIO: comenzar", width / 2, 385);

    // Mensaje final
    fill(255, 190, 220);
    textSize(18);
    text("¡Que comience la aventura!", width / 2, 445);
}

    void pantallaGameOver() {

        fill(0, 0, 0, 200);
        rect(100, 175, 500, 150, 15);

        fill(255, 80, 90);
        textAlign(CENTER);
        textSize(35);
        text("GAME OVER", width / 2, 225);

        fill(255);
        textSize(20);
        text("Puntuacion: " + puntos, width / 2, 260);

        textSize(16);
        text("Presiona R para volver a jugar", width / 2, 295);
    }

    @Override
    public void keyPressed() {

        if (key == ' ' && !iniciado && !terminado) {

            iniciado = true;
            ultimoMovimiento = millis();
        }

        if (terminado && (key == 'r' || key == 'R')) {

            iniciarJuego();
        }

        if (!iniciado || terminado) {
            return;
        }

        if (keyCode == UP && direccionY != 1) {
            siguienteX = 0;
            siguienteY = -1;
        }

        if (keyCode == DOWN && direccionY != -1) {
            siguienteX = 0;
            siguienteY = 1;
        }

        if (keyCode == LEFT && direccionX != 1) {
            siguienteX = -1;
            siguienteY = 0;
        }

        if (keyCode == RIGHT && direccionX != -1) {
            siguienteX = 1;
            siguienteY = 0;
        }
    }
    void dibujarDoroInicio(float x, float y) {

    pushMatrix();
    translate(x, y);
    scale(3);

    // Cabello rosa
    fill(245, 135, 190);
    ellipse(5, 5, 10, 10);
    ellipse(14, 5, 10, 10);
    ellipse(4, 2, 6, 8);
    ellipse(11, 1, 7, 9);
    ellipse(17, 3, 6, 8);

    // Cabeza blanca
    fill(255);
    ellipse(10, 11, 20, 18);

    // Flequillo rosa
    fill(245, 135, 190);
    ellipse(6, 5, 9, 7);
    ellipse(13, 5, 10, 7);

    // Ojos
    fill(35);
    ellipse(6, 11, 3, 4);
    ellipse(14, 11, 3, 4);

    // Mejillas
    fill(255, 170, 190);
    ellipse(4, 15, 3, 2);
    ellipse(16, 15, 3, 2);

    // Boca
    fill(50);
    ellipse(10, 16, 3, 2);

    popMatrix();
}
}
