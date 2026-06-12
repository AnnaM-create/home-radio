package smart.home;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class RadioTest {
    @Test
    void defaultConstructorShouldSetTenStations() {
        Radio radio = new Radio();
        Assertions.assertEquals(10, radio.getStationCount());
        Assertions.assertEquals(0, radio.getCurrentStation());
        Assertions.assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void customConstructorShouldSetSpecifiedStations() {
        Radio radio = new Radio(5);
        Assertions.assertEquals(5, radio.getStationCount());
        Assertions.assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void nextShouldIncrementWhenNotAtMax() {
        Radio radio = new Radio(5);
        radio.setCurrentStation(2);
        radio.next();
        Assertions.assertEquals(3, radio.getCurrentStation()); // Ветка else
    }

    @Test
    void nextShouldWrapToZeroAtMax() {
        Radio radio = new Radio(5);
        radio.setCurrentStation(4); // 5 станций -> макс. индекс 4
        radio.next();
        Assertions.assertEquals(0, radio.getCurrentStation()); // Ветка if
    }

    @Test
    void prevShouldDecrementWhenNotAtMin() {
        Radio radio = new Radio(5);
        radio.setCurrentStation(3);
        radio.prev();
        Assertions.assertEquals(2, radio.getCurrentStation()); // Ветка else
    }

    @Test
    void prevShouldWrapToMaxAtZero() {
        Radio radio = new Radio(5);
        radio.setCurrentStation(0);
        radio.prev();
        Assertions.assertEquals(4, radio.getCurrentStation()); // Ветка if
    }

    @Test
    void setCurrentStationShouldSetValidValue() {
        Radio radio = new Radio(5);
        radio.setCurrentStation(3);
        Assertions.assertEquals(3, radio.getCurrentStation()); // Ветка if
    }

    @Test
    void setCurrentStationShouldIgnoreNegativeValue() {
        Radio radio = new Radio(5);
        radio.setCurrentStation(3);
        radio.setCurrentStation(-1);
        Assertions.assertEquals(3, radio.getCurrentStation()); // Ветка false (<0)
    }

    @Test
    void setCurrentStationShouldIgnoreValueEqualToCount() {
        Radio radio = new Radio(5);
        radio.setCurrentStation(3);
        radio.setCurrentStation(5); // Должно игнорироваться, т.к. < stationCount
        Assertions.assertEquals(3, radio.getCurrentStation()); // Ветка false (>=count)
    }

    @Test
    void increaseVolumeShouldIncrementWhenLessThanMax() {
        Radio radio = new Radio();
        radio.increaseVolume();
        Assertions.assertEquals(1, radio.getCurrentVolume());
    }

    @Test
    void increaseVolumeShouldNotChangeAtMax() {
        Radio radio = new Radio();
        for (int i = 0; i < 100; i++) radio.increaseVolume();
        radio.increaseVolume();
        Assertions.assertEquals(100, radio.getCurrentVolume());
    }

    @Test
    void decreaseVolumeShouldDecrementWhenGreaterThanMin() {
        Radio radio = new Radio();
        radio.increaseVolume();
        radio.decreaseVolume();
        Assertions.assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void decreaseVolumeShouldNotChangeAtMin() {
        Radio radio = new Radio();
        radio.decreaseVolume();
        Assertions.assertEquals(0, radio.getCurrentVolume());
    }
    @Test
    void constructorShouldSetMinimumOneStationWhenInvalidValueProvided() {
        Radio radio = new Radio(0);
        Assertions.assertEquals(1, radio.getStationCount());

        Radio radio2 = new Radio(-5);
        Assertions.assertEquals(1, radio2.getStationCount());
    }
}