package shadow.decorator;

import shadow.enemy.Enemy;
import shadow.tower.Tower;

public class ChainLightningDecorator extends TowerDecorator {

    public ChainLightningDecorator(Tower tower) {
        super(tower);
    }

    @Override
    public int getDamage() {
        return wrappedTower.getDamage() + 20;
    }

    @Override
    public boolean hasChainLightning() {
        return true;
    }

    @Override
    public String getDescription() {
        return wrappedTower.getDescription() + " + [Rayo Encadenado]";
    }

    @Override
    public void attack(Enemy enemy) {
        wrappedTower.attack(enemy);
        // Chain: 60% damage to nearby enemies (simulated as extra hit)
        enemy.takeDamage((int) (getDamage() * 0.6));
    }
}
