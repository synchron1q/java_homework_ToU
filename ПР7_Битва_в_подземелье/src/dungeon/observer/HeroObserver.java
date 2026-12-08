package dungeon.observer;

import dungeon.model.Hero;

public interface HeroObserver {
    void onStatsChanged(Hero hero, String reason);
}
