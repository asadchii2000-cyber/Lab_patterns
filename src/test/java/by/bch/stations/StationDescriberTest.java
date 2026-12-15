
package by.bch.stations;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Проверка работы класса StationDescriber
 * для всех типов железнодорожных станций.
 */
class StationDescriberTest {

    /**
     * Проверка описания пассажирской станции.
     */
    @Test
    void passenger() {
        Station station = StationFactory.create(
                StationType.PASSENGER,
                "Гомель-Пассажирский"
        );

        assertEquals(
                "Гомель-Пассажирский: пассажирская станция, посадка и высадка",
                new StationDescriber().describe(station)
        );
    }

    /**
     * Проверка описания грузовой станции.
     */
    @Test
    void freight() {
        Station station = StationFactory.create(
                StationType.FREIGHT,
                "Речица"
        );

        assertEquals(
                "Речица: грузовая станция, погрузка и выгрузка",
                new StationDescriber().describe(station)
        );
    }

    /**
     * Проверка описания сортировочной станции.
     */
    @Test
    void sorting() {
        Station station = StationFactory.create(
                StationType.SORTING,
                "Гомель-Сортировочный"
        );

        assertEquals(
                "Гомель-Сортировочный: сортировочная станция, формирование составов",
                new StationDescriber().describe(station)
        );
    }

    /**
     * Проверка нового типа TECHNICAL.
     */
    @Test
    void technical() {
        Station station = StationFactory.create(
                StationType.TECHNICAL,
                "Гомель-Технический"
        );

        assertEquals(
                "Гомель-Технический: техническая станция, ремонт и осмотр составов",
                new StationDescriber().describe(station)
        );
    }
}
