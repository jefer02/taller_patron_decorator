package shadow.enemy;

import java.util.ArrayList;
import java.util.List;

public class EnemyFactory {

    public static List<Enemy> createWave(int waveNumber) {
        List<Enemy> enemies = new ArrayList<>();

        switch (waveNumber) {
            case 1:
                enemies.add(new Enemy("Akari", 80, 1, "normal", 10));
                enemies.add(new Enemy("Akari", 80, 1, "normal", 10));
                enemies.add(new Enemy("Akari", 80, 1, "normal", 10));
                break;
            case 2:
                enemies.add(new Enemy("Meliodas", 120, 1, "normal", 15));
                enemies.add(new Enemy("Meliodas", 120, 1, "normal", 15));
                enemies.add(new Enemy("Meliodas", 120, 2, "normal", 15));
                break;
            case 3:
                enemies.add(new Enemy("Eren", 150, 1, "normal", 20));
                enemies.add(new Enemy("Eren", 150, 2, "normal", 20));
                enemies.add(new Enemy("Eren", 150, 2, "normal", 20));
                enemies.add(new Enemy("Eren", 150, 1, "normal", 20));
                break;
            case 4:
                enemies.add(new Enemy("Levi", 200, 2, "normal", 25));
                enemies.add(new Enemy("Levi", 200, 2, "normal", 25));
                enemies.add(new Enemy("Levi", 200, 3, "normal", 25));
                break;
            case 5:
                enemies.add(new Enemy("Mikasa", 250, 2, "miniboss", 40));
                enemies.add(new Enemy("Mikasa", 250, 2, "miniboss", 40));
                enemies.add(new Enemy("Levi", 200, 2, "normal", 25));
                break;
            case 6:
                enemies.add(new Enemy("Tanjiro", 300, 2, "normal", 30));
                enemies.add(new Enemy("Tanjiro", 300, 2, "normal", 30));
                enemies.add(new Enemy("Tanjiro", 300, 3, "normal", 30));
                enemies.add(new Enemy("Tanjiro", 300, 2, "normal", 30));
                break;
            case 7:
                enemies.add(new Enemy("Nezuko", 280, 3, "normal", 35));
                enemies.add(new Enemy("Nezuko", 280, 3, "normal", 35));
                enemies.add(new Enemy("Nezuko", 280, 4, "normal", 35));
                break;
            case 8:
                enemies.add(new Enemy("Zenitsu", 350, 3, "normal", 40));
                enemies.add(new Enemy("Zenitsu", 350, 3, "normal", 40));
                enemies.add(new Enemy("Zenitsu", 350, 3, "normal", 40));
                enemies.add(new Enemy("Zenitsu", 350, 2, "normal", 40));
                break;
            case 9:
                enemies.add(new Enemy("Inosuke", 400, 3, "miniboss", 50));
                enemies.add(new Enemy("Inosuke", 400, 3, "miniboss", 50));
                enemies.add(new Enemy("Zenitsu", 350, 3, "normal", 40));
                break;
            case 10:
                enemies.add(new Enemy("Rengoku", 600, 2, "miniboss", 80));
                enemies.add(new Enemy("Rengoku", 600, 3, "miniboss", 80));
                enemies.add(new Enemy("Inosuke", 400, 3, "miniboss", 50));
                break;
            case 11:
                enemies.add(new Enemy("Gojo", 700, 2, "miniboss", 90));
                enemies.add(new Enemy("Gojo", 700, 3, "miniboss", 90));
                enemies.add(new Enemy("Gojo", 700, 2, "miniboss", 90));
                break;
            case 12:
                enemies.add(new Enemy("Sukuna", 850, 2, "miniboss", 100));
                enemies.add(new Enemy("Sukuna", 850, 3, "miniboss", 100));
                enemies.add(new Enemy("Gojo", 700, 2, "miniboss", 90));
                break;
            case 13:
                enemies.add(new Enemy("Yuji", 500, 4, "normal", 70));
                enemies.add(new Enemy("Yuji", 500, 4, "normal", 70));
                enemies.add(new Enemy("Sukuna", 850, 2, "miniboss", 100));
                enemies.add(new Enemy("Yuji", 500, 3, "normal", 70));
                break;
            case 14:
                enemies.add(new Enemy("Megumi", 600, 3, "miniboss", 85));
                enemies.add(new Enemy("Megumi", 600, 3, "miniboss", 85));
                enemies.add(new Enemy("Sukuna", 850, 2, "miniboss", 100));
                enemies.add(new Enemy("Megumi", 600, 4, "miniboss", 85));
                break;
            case 15:
                enemies.add(new Enemy("Gojo Supremo", 1200, 2, "miniboss", 150));
                enemies.add(new Enemy("Sukuna Final", 1400, 2, "miniboss", 175));
                enemies.add(new Enemy("Megumi", 600, 3, "miniboss", 85));
                break;
            case 16:
                enemies.add(new Enemy("Kashimo", 1800, 2, "boss", 200));
                enemies.add(new Enemy("Kashimo", 1800, 3, "boss", 200));
                enemies.add(new Enemy("Traidor Kashimo", 1000, 3, "miniboss", 120));
                break;
            case 17:
                enemies.add(new Enemy("Quin-Shua", 2200, 2, "boss", 250));
                enemies.add(new Enemy("Quin-Shua", 2200, 2, "boss", 250));
                enemies.add(new Enemy("Guardia Quin", 800, 3, "normal", 80));
                enemies.add(new Enemy("Guardia Quin", 800, 3, "normal", 80));
                break;
            case 18:
                enemies.add(new Enemy("Arseous", 2800, 2, "boss", 300));
                enemies.add(new Enemy("Arseous Elite", 1500, 3, "miniboss", 150));
                enemies.add(new Enemy("Arseous Elite", 1500, 3, "miniboss", 150));
                enemies.add(new Enemy("Arseous", 2800, 1, "boss", 300));
                break;
            case 19:
                enemies.add(new Enemy("Rey Sócrates - Fase 1", 4000, 1, "boss", 400));
                enemies.add(new Enemy("Guardia Real", 1200, 3, "miniboss", 100));
                enemies.add(new Enemy("Guardia Real", 1200, 3, "miniboss", 100));
                enemies.add(new Enemy("Guardia Real Elite", 2000, 2, "miniboss", 150));
                break;
            case 20:
                enemies.add(new Enemy("⚡ REY SÓCRATES FINAL ⚡", 8000, 1, "boss", 1000));
                enemies.add(new Enemy("Kashimo Resucitado", 3000, 2, "boss", 300));
                enemies.add(new Enemy("Quin-Shua Resucitado", 3000, 2, "boss", 300));
                enemies.add(new Enemy("Arseous Resucitado", 3000, 2, "boss", 300));
                break;
            default:
                enemies.add(new Enemy("Soldado Genérico", 100 + waveNumber * 20, 1, "normal", 10));
        }

        return enemies;
    }
}
