package ru.mipt.bit.platformer.input;

import ru.mipt.bit.platformer.control.TankCommand;

public record TankKeyBinding(TankCommand command, int... keyCodes) {

    public TankKeyBinding {
        keyCodes = keyCodes.clone();
    }

    @Override
    public int[] keyCodes() {
        return keyCodes.clone();
    }


    boolean isPressed(KeyStateProvider keys) {
        for (int keyCode : keyCodes) {
            if (keys.isKeyPressed(keyCode)) {
                return true;
            }
        }
        return false;
    }
}