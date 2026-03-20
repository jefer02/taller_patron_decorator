package shadow.decorator;

import shadow.enemy.Enemy;
import shadow.tower.Tower;

public class GoldGeneratorDecorator extends TowerDecorator {

    private static final int GOLD_PER_TICK = 5;

    public GoldGeneratorDecorator(Tower tower) {
        super(tower);
    }

    @Override
    public int getGoldPerTick() {
        return wrappedTower.getGoldPerTick() + GOLD_PER_TICK;
    }

    @Override
    public String getDescription() {
        return wrappedTower.getDescription() + " + [Generador de Oro]";
    }

    @Override
    public void attack(Enemy enemy) {
        wrappedTower.attack(enemy);
    }
}
