package shadow.decorator;

import shadow.enemy.Enemy;
import shadow.tower.Tower;

public class FlameShotDecorator extends TowerDecorator {

    private static final int BURN_DAMAGE = 8;
    private static final int BURN_TICKS = 3;

    public FlameShotDecorator(Tower tower) {
        super(tower);
    }

    @Override
    public int getDamage() {
        return wrappedTower.getDamage() + 12;
    }

    @Override
    public String getDescription() {
        return wrappedTower.getDescription() + " + [Llama Ardiente]";
    }

    @Override
    public boolean hasFlameShot() {
        return true;
    }

    @Override
    public void attack(Enemy enemy) {
        wrappedTower.attack(enemy);
        enemy.applyBurn(BURN_DAMAGE, BURN_TICKS);
    }
}
