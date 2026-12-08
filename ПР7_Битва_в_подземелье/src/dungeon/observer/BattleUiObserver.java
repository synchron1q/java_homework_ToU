package dungeon.observer;

import dungeon.model.Hero;

public class BattleUiObserver implements HeroObserver {
    @Override
    public void onStatsChanged(Hero hero, String reason) {
        System.out.println(
            "[UI] " + reason + " -> HP=" + hero.getHp() +
            ", Атака=" + hero.getAttackPower() +
            ", Защита=" + hero.getDefense()
        );
    }
}
