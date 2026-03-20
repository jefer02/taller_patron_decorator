package shadow.decorator;

import shadow.enemy.Enemy;
import shadow.tower.Tower;

public class ShadowStrikeDecorator extends TowerDecorator {

    public ShadowStrikeDecorator(Tower tower) {
        super(tower);
    }

    @Override
    public int getDamage() {
        return wrappedTower.getDamage() + 30;
    }

    @Override
    public int getAttackSpeed() {
        return (int) (wrappedTower.getAttackSpeed() * 0.75);
    }

    @Override
    public String getDescription() {
        return wrappedTower.getDescription() + " + [Golpe Oscuro]";
    }

    @Override
    public void attack(Enemy enemy) {
        wrappedTower.attack(enemy);
        // Critical hit chance: always crits on first hit
        enemy.takeDamage((int) (getDamage() * 0.5));
    }
}
