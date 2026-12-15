
package by.bch.stations;

import java.util.EnumMap;
import java.util.Map;

/**
 * Формирует краткое описание станции.
 * Для выбора описания используется Map вместо цепочки if.
 */
public class StationDescriber {

    // Для каждого типа станции хранится соответствующее описание.
    private static final Map<StationType, String> DESCRIPTIONS =
            new EnumMap<>(StationType.class);

    // Заполняем таблицу описаний.
    static {
        DESCRIPTIONS.put(
                StationType.PASSENGER,
                "пассажирская станция, посадка и высадка"
        );

        DESCRIPTIONS.put(
                StationType.FREIGHT,
                "грузовая станция, погрузка и выгрузка"
        );

        DESCRIPTIONS.put(
                StationType.SORTING,
                "сортировочная станция, формирование составов"
        );

        DESCRIPTIONS.put(
                StationType.TECHNICAL,
                "техническая станция, ремонт и осмотр составов"
        );
    }

    /**
     * Возвращает описание станции в зависимости от её типа.
     */
    public String describe(Station station) {
        String description = DESCRIPTIONS.get(station.getType());

        if (description == null) {
            throw new IllegalArgumentException("Неизвестный тип");
        }

        return station.getName() + ": " + description;
    }
}
