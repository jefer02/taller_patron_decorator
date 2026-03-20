package shadow.tower;

import shadow.enemy.Enemy;

public interface Tower {
    int getDamage();
    int getAttackSpeed(); // milliseconds between attacks (lower = faster)
    String getDescription();
    void attack(Enemy enemy);
    int getShieldAmount();
    boolean hasIceShot();
    boolean hasFlameShot();
    boolean hasMultiShot();
    boolean hasChainLightning();
    boolean isUltimate();
    int getGoldPerTick();
}
