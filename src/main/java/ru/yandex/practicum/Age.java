package ru.yandex.practicum;

public enum Age {
    CHILD, ADULT;

    @Override
    public String toString(){
        return name().toUpperCase();
    }
}
