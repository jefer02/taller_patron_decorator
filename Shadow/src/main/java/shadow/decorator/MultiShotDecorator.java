package shadow.decorator;

import shadow.enemy.Enemy;
import shadow.tower.Tower;

public class MultiShotDecorator extends TowerDecorator {

    public MultiShotDecorator(Tower tower) {
        super(tower);
    }

    @Override
    public int getDamage() {
        return wrappedTower.getDamage() + 8;
    }

    @Override
    public boolean hasMultiShot() {
        return true;
    }

    @Override
    public String getDescription() {
        return wrappedTower.getDescription() + " + [Disparo Múltiple]";
    }

    @Override
    public void attack(Enemy enemy) {
        // Hits the primary target
        wrappedTower.attack(enemy);
        // Extra damage to simulate splash
        enemy.takeDamage(getDamage() / 2);
    }
}
