package shadow.wave;

import shadow.decorator.*;
import shadow.enemy.Enemy;
import shadow.enemy.EnemyFactory;
import shadow.tower.ShadowBaseTower;
import shadow.tower.Tower;

import java.util.*;
import java.util.concurrent.*;

public class GameState {

    private static GameState instance;

    private Tower tower;
    private List<Enemy> currentEnemies;
    private int currentWave;
    private int towerHp;
    private int maxTowerHp;
    private int gold;
    private int revengePoints;
    private boolean waveActive;
    private boolean gameOver;
    private boolean gameWon;
    private List<Map<String, Object>> dialogues;
    private List<Map<String, Object>> damageNumbers;
    private List<String> appliedDecorators;
    private ScheduledExecutorService scheduler;
    private ScheduledFuture<?> attackTask;
    private ScheduledFuture<?> tickTask;
    private ScheduledFuture<?> goldTask;

    // Decorator costs
    private static final Map<String, Integer> DECORATOR_COSTS = new LinkedHashMap<>();

    static {
        DECORATOR_COSTS.put("RapidFire", 50);
        DECORATOR_COSTS.put("IceShot", 80);
        DECORATOR_COSTS.put("FlameShot", 80);
        DECORATOR_COSTS.put("ShieldGenerator", 100);
        DECORATOR_COSTS.put("GoldGenerator", 120);
        DECORATOR_COSTS.put("MultiShot", 150);
        DECORATOR_COSTS.put("ChainLightning", 200);
        DECORATOR_COSTS.put("AoeSplash", 175);
        DECORATOR_COSTS.put("ShadowStrike", 160);
        DECORATOR_COSTS.put("UltimateRevenge", 500);
    }

    private GameState() {
        reset();
    }

    public static synchronized GameState getInstance() {
        if (instance == null) instance = new GameState();
        return instance;
    }

    public synchronized void reset() {
        tower = new ShadowBaseTower();
        currentEnemies = new ArrayList<>();
        currentWave = 0;
        towerHp = 200;
        maxTowerHp = 200;
        gold = 150;
        revengePoints = 0;
        waveActive = false;
        gameOver = false;
        gameWon = false;
        dialogues = new ArrayList<>();
        damageNumbers = new ArrayList<>();
        appliedDecorators = new ArrayList<>();
        if (scheduler != null) scheduler.shutdownNow();
        scheduler = Executors.newScheduledThreadPool(4);
        addDialogue("AKAME", "Shadow, prepárate. El reino corrupto nos ataca.");
        addDialogue("YUKI", "¡Hora de congelar algunos soldados! ❄️ ¡Esto va a ser divertido!");
        addDialogue("SHADOW", "Esta vez no fallaré. ¡Los detendré a todos!");
    }

    public synchronized String applyDecorator(String name) {
        if (!DECORATOR_COSTS.containsKey(name)) return "Decorador desconocido.";
        int cost = DECORATOR_COSTS.get(name);
        if (gold < cost) return "¡Oro insuficiente! Necesitas " + cost + " de oro.";
        if (appliedDecorators.contains(name)) return "¡Ya aplicaste " + name + "!";

        gold -= cost;
        appliedDecorators.add(name);

        switch (name) {
            case "RapidFire": tower = new RapidFireDecorator(tower); break;
            case "IceShot": tower = new IceShotDecorator(tower); break;
            case "FlameShot": tower = new FlameShotDecorator(tower); break;
            case "ShieldGenerator": tower = new ShieldGeneratorDecorator(tower); break;
            case "GoldGenerator": tower = new GoldGeneratorDecorator(tower); break;
            case "MultiShot": tower = new MultiShotDecorator(tower); break;
            case "ChainLightning": tower = new ChainLightningDecorator(tower); break;
            case "AoeSplash": tower = new AoeSplashDecorator(tower); break;
            case "ShadowStrike": tower = new ShadowStrikeDecorator(tower); break;
            case "UltimateRevenge":
                tower = new UltimateRevengeDecorator(tower);
                addDialogue("YUKI", "¡La torre ahora es prácticamente un dios vengador… por 30 segundos! 💥");
                addDialogue("AKAME", "Inútil… dice el que va a perder su corona. Shadow, termina esto.");
                break;
        }

        triggerDecoratorDialogue(name);
        return "OK:" + name + " aplicado.";
    }

    private void triggerDecoratorDialogue(String name) {
        switch (name) {
            case "IceShot":
                addDialogue("YUKI", "¡Congelado! Parece el Rey Sócrates cuando le dijiste que eras mejor héroe ❄️😂");
                break;
            case "FlameShot":
                addDialogue("AKAME", "El fuego purifica la traición. Muy apropiado, Shadow.");
                break;
            case "RapidFire":
                addDialogue("YUKI", "¡Más rápido, más rápido! ¡Parece que la torre tomó café! ☕");
                break;
            case "ShieldGenerator":
                addDialogue("AKAME", "Buena decisión. Un guerrero que no protege su posición es un guerrero muerto.");
                break;
            case "GoldGenerator":
                addDialogue("YUKI", "¡Oro! ¡Oro! ¿Lo puedo usar para comprar helado? 🍦");
                break;
            case "MultiShot":
                addDialogue("AKAME", "Múltiples objetivos. Eficiente. Me gusta.");
                break;
            case "ChainLightning":
                addDialogue("YUKI", "¡RAYO! ¡Como cuando Sócrates vio su reflejo y le dio vergüenza! ⚡😂");
                break;
            case "ShadowStrike":
                addDialogue("SHADOW", "Este golpe... lleva toda mi rabia. Por la traición de Kashimo.");
                break;
            case "AoeSplash":
                addDialogue("AKAME", "Daño en área. Que ningún soldado del rey escape.");
                break;
        }
        if (appliedDecorators.size() >= 5) {
            addDialogue("YUKI", "¡La torre tiene tantas mejoras que parece un árbol de navidad! 🎄");
        }
    }

    public synchronized void startWave() {
        if (waveActive || gameOver || gameWon) return;
        if (currentWave >= 20) { gameWon = true; return; }

        currentWave++;
        waveActive = true;
        currentEnemies = EnemyFactory.createWave(currentWave);
        emitWaveDialogue(currentWave);

        // Attack loop
        long attackInterval = Math.max(400, tower.getAttackSpeed());
        attackTask = scheduler.scheduleAtFixedRate(this::performAttack, 500, attackInterval, TimeUnit.MILLISECONDS);

        // Enemy tick / movement loop
        tickTask = scheduler.scheduleAtFixedRate(this::tickEnemies, 500, 300, TimeUnit.MILLISECONDS);

        // Gold generation
        if (tower.getGoldPerTick() > 0) {
            goldTask = scheduler.scheduleAtFixedRate(() -> {
                synchronized (this) { gold += tower.getGoldPerTick(); }
            }, 1000, 2000, TimeUnit.MILLISECONDS);
        }
    }

    private void performAttack() {
        synchronized (this) {
            List<Enemy> targets = currentEnemies.stream()
                    .filter(e -> e.isAlive() && !e.hasReachedEnd())
                    .sorted(Comparator.comparingDouble(Enemy::getPositionX).reversed())
                    .collect(java.util.stream.Collectors.toList());

            if (targets.isEmpty()) return;

            Enemy primary = targets.get(0);
            int dmgBefore = primary.getCurrentHp();
            tower.attack(primary);
            int dmgDealt = dmgBefore - primary.getCurrentHp();

            addDamageNumber(dmgDealt, primary.getName(),
                    tower.hasIceShot() ? "ice" :
                    tower.hasFlameShot() ? "fire" :
                    tower.hasChainLightning() ? "lightning" :
                    tower.isUltimate() ? "ultimate" : "normal");

            // MultiShot hits a second target
            if (tower.hasMultiShot() && targets.size() > 1) {
                Enemy second = targets.get(1);
                int dmg2 = second.getCurrentHp();
                tower.attack(second);
                addDamageNumber(dmg2 - second.getCurrentHp(), second.getName(), "normal");
            }

            checkEnemiesDefeated();
        }
    }

    private void tickEnemies() {
        synchronized (this) {
            boolean anyReachedEnd = false;
            for (Enemy e : currentEnemies) {
                e.tick();
                if (e.hasReachedEnd() && e.isAlive()) {
                    anyReachedEnd = true;
                    int dmg = 20;
                    int shield = tower.getShieldAmount();
                    int actualDmg = Math.max(5, dmg - shield / 5);
                    towerHp -= actualDmg;
                    e.takeDamage(e.getCurrentHp()); // kill it
                    addDialogue("YUKI", "¡Uno pasó! Shadow, ¡concéntrate! 😱");
                }
            }
            if (towerHp <= 0) {
                towerHp = 0;
                gameOver = true;
                waveActive = false;
                cancelTasks();
                addDialogue("AKAME", "Shadow... esto no ha terminado. Nos reagruparemos.");
                addDialogue("YUKI", "No llores Shadow, el hielo se derrite con las lágrimas 😢 Pero me alegra que no seas el Rey Sócrates.");
            }
            checkEnemiesDefeated();
        }
    }

    private void checkEnemiesDefeated() {
        boolean allDead = currentEnemies.stream().allMatch(e -> !e.isAlive() || e.hasReachedEnd());
        if (allDead && waveActive) {
            waveActive = false;
            cancelTasks();
            // Award gold
            int baseGold = 30 + currentWave * 10;
            gold += baseGold;
            // Award revenge points
            int rp = currentEnemies.stream().filter(e -> !e.isAlive()).mapToInt(Enemy::getRevengePoints).sum();
            revengePoints += rp;
            addDialogue("AKAME", "Oleada " + currentWave + " superada. Descansa un momento, Shadow.");
            if (currentWave == 20) {
                gameWon = true;
                addDialogue("SHADOW", "¡LO HICE! ¡Kashimo, Quin-Shua, Arseous, Rey Sócrates... la venganza es mía!");
                addDialogue("YUKI", "¡¡¡VICTORIA!!! 🎉🎊 ¡Ahora SÍ puedo comprar mi helado de celebración! 🍦");
                addDialogue("AKAME", "Bien hecho, Shadow. Siempre supe que lo lograrías. ...No se lo digas a nadie.");
            }
        }
    }

    private void cancelTasks() {
        if (attackTask != null) attackTask.cancel(false);
        if (tickTask != null) tickTask.cancel(false);
        if (goldTask != null) goldTask.cancel(false);
    }

    private void emitWaveDialogue(int wave) {
        if (wave == 1) addDialogue("AKAME", "¡Comienzan las oleadas! No los dejes pasar, Shadow.");
        else if (wave == 5) addDialogue("YUKI", "¡Oleada 5! Mikasa está aquí... ¡ese cabello me da miedo! 😂");
        else if (wave == 10) addDialogue("AKAME", "¡Rengoku! Un guerrero poderoso. Shadow, no subestimes el fuego.");
        else if (wave == 15) addDialogue("YUKI", "¡Gojo y Sukuna juntos?! ¡Esto es básicamente imposible! ...Shadow, tú puedes. Creo 😅");
        else if (wave == 16) {
            addDialogue("SHADOW", "Kashimo... llegó tu hora. ¿Recuerdas cuando me llamaste inútil? Esto es la respuesta.");
            addDialogue("AKAME", "¡Oleada 16! Kashimo se acerca… ¡no lo dejes pasar, Shadow!");
        } else if (wave == 17) addDialogue("YUKI", "¡Quin-Shua! ¡Otro traidor! ¡Si pierdes congelo todo el reino… empezando por ti! ❄️");
        else if (wave == 18) addDialogue("SHADOW", "Arseous. El último traidor antes del rey. No escaparás.");
        else if (wave == 19) addDialogue("AKAME", "El Rey Sócrates envía su guardia real. Preparate para el asalto final.");
        else if (wave == 20) {
            addDialogue("SHADOW", "REY SÓCRATES. Me llamaste inútil. ¡Hoy demuestro quién es el verdaderamente inútil!");
            addDialogue("YUKI", "¡Oleada 20! ¡El jefe final! ¡Shadow, te doy todo mi apoyo y mis mejores chistes de hielo! 🧊");
            addDialogue("AKAME", "Esto es por nosotras también, Shadow. Acaba con él.");
        } else {
            addDialogue("AKAME", "Oleada " + wave + ". Mantén la concentración.");
        }
    }

    public synchronized void addDialogue(String speaker, String message) {
        Map<String, Object> d = new LinkedHashMap<>();
        d.put("speaker", speaker);
        d.put("message", message);
        d.put("time", System.currentTimeMillis());
        dialogues.add(d);
        if (dialogues.size() > 20) dialogues.remove(0);
    }

    private void addDamageNumber(int dmg, String enemy, String type) {
        Map<String, Object> dn = new LinkedHashMap<>();
        dn.put("damage", dmg);
        dn.put("enemy", enemy);
        dn.put("type", type);
        dn.put("id", System.currentTimeMillis() + "-" + (int)(Math.random()*1000));
        damageNumbers.add(dn);
        if (damageNumbers.size() > 10) damageNumbers.remove(0);
    }

    // Getters for API
    public synchronized Map<String, Object> getStateSnapshot() {
        Map<String, Object> state = new LinkedHashMap<>();
        state.put("wave", currentWave);
        state.put("waveActive", waveActive);
        state.put("gameOver", gameOver);
        state.put("gameWon", gameWon);
        state.put("towerHp", towerHp);
        state.put("maxTowerHp", maxTowerHp);
        state.put("gold", gold);
        state.put("revengePoints", revengePoints);
        state.put("towerDamage", tower.getDamage());
        state.put("towerSpeed", tower.getAttackSpeed());
        state.put("towerDescription", tower.getDescription());
        state.put("towerShield", tower.getShieldAmount());
        state.put("towerGoldPerTick", tower.getGoldPerTick());
        state.put("hasIce", tower.hasIceShot());
        state.put("hasFire", tower.hasFlameShot());
        state.put("hasMulti", tower.hasMultiShot());
        state.put("hasLightning", tower.hasChainLightning());
        state.put("isUltimate", tower.isUltimate());
        state.put("appliedDecorators", new ArrayList<>(appliedDecorators));
        state.put("dialogues", new ArrayList<>(dialogues));
        state.put("damageNumbers", new ArrayList<>(damageNumbers));

        List<Map<String, Object>> enemyList = new ArrayList<>();
        for (Enemy e : currentEnemies) {
            Map<String, Object> em = new LinkedHashMap<>();
            em.put("name", e.getName());
            em.put("hp", e.getCurrentHp());
            em.put("maxHp", e.getMaxHp());
            em.put("hpPercent", e.getHpPercent());
            em.put("alive", e.isAlive());
            em.put("frozen", e.isFrozen());
            em.put("burning", e.getBurnTicks() > 0);
            em.put("type", e.getType());
            em.put("positionX", e.getPositionX());
            em.put("reachedEnd", e.hasReachedEnd());
            enemyList.add(em);
        }
        state.put("enemies", enemyList);

        // Decorator shop
        List<Map<String, Object>> shop = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : DECORATOR_COSTS.entrySet()) {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("id", entry.getKey());
            item.put("cost", entry.getValue());
            item.put("applied", appliedDecorators.contains(entry.getKey()));
            item.put("canAfford", gold >= entry.getValue());
            shop.add(item);
        }
        state.put("shop", shop);

        return state;
    }
}
