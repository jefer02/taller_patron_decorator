package shadow.decorator;

import shadow.enemy.Enemy;
import shadow.tower.Tower;

public class RapidFireDecorator extends TowerDecorator {

    public RapidFireDecorator(Tower tower) {
        super(tower);
    }

    @Override
    public int getAttackSpeed() {
        return (int) (wrappedTower.getAttackSpeed() * 0.6);
    }

    @Override
    public int getDamage() {
        return wrappedTower.getDamage() + 5;
    }

    @Override
    public String getDescription() {
        return wrappedTower.getDescription() + " + [Fuego Rápido]";
    }

    @Override
    public void attack(Enemy enemy) {
        wrappedTower.attack(enemy);
    }
}
