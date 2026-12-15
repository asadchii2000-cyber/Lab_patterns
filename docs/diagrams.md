
# UML-диаграммы шаблонов проектирования

## 1. Singleton (одиночка)

```mermaid
classDiagram
    class Config {
        -Config instance$
        -String divisionName
        -Config()
        +getInstance() Config$
        +getDivisionName() String
    }

    Config --> Config : единственный экземпляр
```

## 2. Observer (наблюдатель)

```mermaid
classDiagram
    class StationRegistry {
        -List~Station~ stations
        -List~StationListener~ listeners
        +subscribe(StationListener listener)
        +add(Station station)
        +getStations() List~Station~
    }

    class StationListener {
        <<interface>>
        +stationAdded(Station station)
    }

    class Station {
        -String name
        -StationType type
        -int tracks
    }

    StationRegistry "1" o-- "*" StationListener : подписчики
    StationRegistry "1" o-- "*" Station : станции
    StationRegistry ..> StationListener : уведомляет
```
