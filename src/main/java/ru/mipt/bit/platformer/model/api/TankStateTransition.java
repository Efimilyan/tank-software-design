package ru.mipt.bit.platformer.model.api;

@FunctionalInterface
public interface TankStateTransition {
    TankState afterDamage(TankState current, float remainingHealthFraction);
}