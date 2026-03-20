package shadow.enemy;

public class Enemy {

    private String name;
    private int maxHp;
    private int currentHp;
    private int speed; // cells per tick
    private boolean frozen;
    private long frozenUntil;
    private int burnDamage;
    private int burnTicks;
    private boolean alive;
    private String type; // "normal", "boss", "miniboss"
    private int revengePoints; // reward on kill
    private double positionX; // 0.0 to 1.0 along the path

    public Enemy(String name, int hp, int speed, String type, int revengePoints) {
        this.name = name;
        this.maxHp = hp;
        this.currentHp = hp;
        this.speed = speed;
        this.type = type;
        this.revengePoints = revengePoints;
        this.alive = true;
        this.frozen = false;
        this.burnDamage = 0;
        this.burnTicks = 0;
        this.positionX = 0.0;
    }

    public void takeDamage(int damage) {
        if (!alive) return;
        currentHp -= damage;
        if (currentHp <= 0) {
            currentHp = 0;
            alive = false;
        }
    }

    public void freeze(long durationMs) {
        this.frozen = true;
        this.frozenUntil = System.currentTimeMillis() + durationMs;
    }

    public void applyBurn(int damage, int ticks) {
        this.burnDamage = damage;
        this.burnTicks = ticks;
    }

    public void tick() {
        if (!alive) return;
        // Unfreeze if time elapsed
        if (frozen && System.currentTimeMillis() > frozenUntil) {
            frozen = false;
        }
        // Apply burn
        if (burnTicks > 0) {
            takeDamage(burnDamage);
            burnTicks--;
        }
        // Advance along path if not frozen
        if (!frozen) {
            positionX += speed * 0.015;
            if (positionX > 1.0) positionX = 1.0;
        }
    }

    public boolean hasReachedEnd() {
        return positionX >= 1.0;
    }

    // Getters
    public String getName() { return name; }
    public int getMaxHp() { return maxHp; }
    public int getCurrentHp() { return currentHp; }
    public boolean isAlive() { return alive; }
    public boolean isFrozen() { return frozen; }
    public int getBurnTicks() { return burnTicks; }
    public String getType() { return type; }
    public int getRevengePoints() { return revengePoints; }
    public double getPositionX() { return positionX; }
    public int getSpeed() { return speed; }

    public int getHpPercent() {
        return (int) ((currentHp * 100.0) / maxHp);
    }
}
