package shadow.decorator;

import shadow.enemy.Enemy;
import shadow.tower.Tower;

public class AoeSplashDecorator extends TowerDecorator {

    public AoeSplashDecorator(Tower tower) {
        super(tower);
    }

    @Override
    public int getDamage() {
        return wrappedTower.getDamage() + 15;
    }

    @Override
    public String getDescription() {
        return wrappedTower.getDescription() + " + [Explosión en Área]";
    }

    @Override
    public void attack(Enemy enemy) {
        wrappedTower.attack(enemy);
        // AoE radius splash
        enemy.takeDamage(getDamage() / 3);
    }
}
