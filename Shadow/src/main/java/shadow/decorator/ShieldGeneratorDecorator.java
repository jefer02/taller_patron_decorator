package shadow.decorator;

import shadow.enemy.Enemy;
import shadow.tower.Tower;

public class ShieldGeneratorDecorator extends TowerDecorator {

    private static final int SHIELD_BONUS = 30;

    public ShieldGeneratorDecorator(Tower tower) {
        super(tower);
    }

    @Override
    public int getShieldAmount() {
        return wrappedTower.getShieldAmount() + SHIELD_BONUS;
    }

    @Override
    public String getDescription() {
        return wrappedTower.getDescription() + " + [Escudo Divino]";
    }

    @Override
    public void attack(Enemy enemy) {
        wrappedTower.attack(enemy);
    }
}
