package shadow.tower;

import shadow.enemy.Enemy;

public class ShadowBaseTower implements Tower {

    private static final int BASE_DAMAGE = 15;
    private static final int BASE_ATTACK_SPEED = 1500; // ms

    @Override
    public int getDamage() {
        return BASE_DAMAGE;
    }

    @Override
    public int getAttackSpeed() {
        return BASE_ATTACK_SPEED;
    }

    @Override
    public String getDescription() {
        return "Torre Base de Shadow";
    }

    @Override
    public void attack(Enemy enemy) {
        enemy.takeDamage(getDamage());
    }

    @Override
    public int getShieldAmount() {
        return 0;
    }

    @Override
    public boolean hasIceShot() {
        return false;
    }

    @Override
    public boolean hasFlameShot() {
        return false;
    }

    @Override
    public boolean hasMultiShot() {
        return false;
    }

    @Override
    public boolean hasChainLightning() {
        return false;
    }

    @Override
    public boolean isUltimate() {
        return false;
    }

    @Override
    public int getGoldPerTick() {
        return 0;
    }
}
