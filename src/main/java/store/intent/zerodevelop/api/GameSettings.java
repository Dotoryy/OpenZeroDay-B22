package store.intent.zerodevelop.api;

import store.intent.zerodevelop.util.KeyBind;

public interface GameSettings {
    boolean isKeyDown(KeyBind keyBind);

    void setKeyDown(KeyBind keyBind, boolean pressed);

    boolean isViewBobbing();

    void setViewBobbing(boolean enabled);

    boolean isGuiHidden();

    void setHideGui(boolean hidden);

    boolean isShowingDebugMenu();

    void setShowDebugMenu(boolean visible);

    int getFrameRateLimit();

    void setFrameRateLimit(int limit);

    int getThirdPersonViewState();

    void setThirdPersonViewState(int state);

    float getMouseSensitivity();

    void setMouseSensitivity(float sensitivity);

    float getChatOpacity();

    void setChatOpacity(float opacity);
}
