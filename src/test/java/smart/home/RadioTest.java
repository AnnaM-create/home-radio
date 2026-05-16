package smart.home;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RadioTest {

    private Radio radio;

    @BeforeEach
    void setUp() {
        radio = new Radio();
    }

    @Test
    void nextShouldIncrementWhenLessThanNine() {
        radio.setCurrentStation(5);
        radio.next();
        Assertions.assertEquals(6, radio.getCurrentStation());
    }
@Test
void nextShouldWrapToZeroWhenAtNine() {
    radio.setCurrentStation(9);
    radio.next();
    Assertions.assertEquals(0, radio.getCurrentStation());
}
    @Test
    void prevShouldDecrementWhenGreaterThanZero() {
        radio.setCurrentStation(5);
        radio.prev();
        Assertions.assertEquals(4, radio.getCurrentStation());
    }

    @Test
    void prevShouldWrapToNineWhenAtZero() {
        radio.setCurrentStation(0);
        radio.prev();
        Assertions.assertEquals(9, radio.getCurrentStation());
    }

    @Test
    void setCurrentStationShouldSetValidValue() {
        radio.setCurrentStation(3);
        Assertions.assertEquals(3, radio.getCurrentStation());
    }

    @Test
    void setCurrentStationShouldIgnoreInvalidValueBelowZero() {
        radio.setCurrentStation(3);
        radio.setCurrentStation(-1);
        Assertions.assertEquals(3, radio.getCurrentStation());
    }

    @Test
    void setCurrentStationShouldIgnoreInvalidValueAboveNine() {
        radio.setCurrentStation(3);
        radio.setCurrentStation(10);
        Assertions.assertEquals(3, radio.getCurrentStation());
    }

    @Test
    void increaseVolumeShouldIncrementWhenLessThanMax() {
        radio.increaseVolume(); // 0 -> 1
        Assertions.assertEquals(1, radio.getCurrentVolume());
    }

    @Test
    void increaseVolumeShouldNotChangeWhenAtMax() {
        for (int i = 0; i < 100; i++) radio.increaseVolume();
        radio.increaseVolume();
        Assertions.assertEquals(100, radio.getCurrentVolume());
    }

    @Test
    void decreaseVolumeShouldDecrementWhenGreaterThanMin() {
        radio.increaseVolume(); // 0 -> 1
        radio.decreaseVolume();
        Assertions.assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void decreaseVolumeShouldNotChangeWhenAtMin() {
        radio.decreaseVolume(); // 0 -> 0
        Assertions.assertEquals(0, radio.getCurrentVolume());
    }
}