package shadow.decorator;

import shadow.enemy.Enemy;
import shadow.tower.Tower;

public class IceShotDecorator extends TowerDecorator {

    public IceShotDecorator(Tower tower) {
        super(tower);
    }

    @Override
    public int getDamage() {
        return wrappedTower.getDamage() + 10;
    }

    @Override
    public String getDescription() {
        return wrappedTower.getDescription() + " + [Disparo de Hielo]";
    }

    @Override
    public boolean hasIceShot() {
        return true;
    }

    @Override
    public void attack(Enemy enemy) {
        wrappedTower.attack(enemy);
        enemy.freeze(2000); // freeze for 2 seconds
    }
}
