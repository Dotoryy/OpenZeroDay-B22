package store.intent.zerodevelop.api;

public interface Client {
    void enable(String moduleName);

    void disable(String moduleName);

    void toggle(String moduleName);

    boolean isEnabled(String moduleName);

    String getName();

    String getVersion();
}
