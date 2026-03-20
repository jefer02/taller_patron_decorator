package shadow.decorator;

import shadow.enemy.Enemy;
import shadow.tower.Tower;

public class UltimateRevengeDecorator extends TowerDecorator {

    public UltimateRevengeDecorator(Tower tower) {
        super(tower);
    }

    @Override
    public int getDamage() {
        return (int) (wrappedTower.getDamage() * 3.5) + 50;
    }

    @Override
    public int getAttackSpeed() {
        return (int) (wrappedTower.getAttackSpeed() * 0.4);
    }

    @Override
    public boolean isUltimate() {
        return true;
    }

    @Override
    public String getDescription() {
        return wrappedTower.getDescription() + " + [¡VENGANZA FINAL DE SHADOW!]";
    }

    @Override
    public void attack(Enemy enemy) {
        wrappedTower.attack(enemy);
        // Triple damage burst
        enemy.takeDamage(getDamage() * 2);
        enemy.applyBurn(20, 5);
        enemy.freeze(1000);
    }
}
