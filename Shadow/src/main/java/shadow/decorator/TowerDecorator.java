package shadow.decorator;

import shadow.enemy.Enemy;
import shadow.tower.Tower;

public abstract class TowerDecorator implements Tower {

    protected Tower wrappedTower;

    public TowerDecorator(Tower tower) {
        this.wrappedTower = tower;
    }

    @Override
    public int getDamage() {
        return wrappedTower.getDamage();
    }

    @Override
    public int getAttackSpeed() {
        return wrappedTower.getAttackSpeed();
    }

    @Override
    public String getDescription() {
        return wrappedTower.getDescription();
    }

    @Override
    public void attack(Enemy enemy) {
        wrappedTower.attack(enemy);
    }

    @Override
    public int getShieldAmount() {
        return wrappedTower.getShieldAmount();
    }

    @Override
    public boolean hasIceShot() {
        return wrappedTower.hasIceShot();
    }

    @Override
    public boolean hasFlameShot() {
        return wrappedTower.hasFlameShot();
    }

    @Override
    public boolean hasMultiShot() {
        return wrappedTower.hasMultiShot();
    }

    @Override
    public boolean hasChainLightning() {
        return wrappedTower.hasChainLightning();
    }

    @Override
    public boolean isUltimate() {
        return wrappedTower.isUltimate();
    }

    @Override
    public int getGoldPerTick() {
        return wrappedTower.getGoldPerTick();
    }
}
