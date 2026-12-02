package club.model;

public interface Freezable {
    int MAX_FREEZEDAYS = 30;
    void freeze(int days) throws FreezeLimitException;
    int getFrozenDays();
}