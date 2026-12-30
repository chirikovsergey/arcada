# Игра Космическая аркада
# Авторы: Чириковы Алексей и Сергей
# Репозиторий: https://github.com/chirikovsergey/arcada

## Структура проекта:

### Файлы:
/src<br />
├── Main.java          — точка входа, запускает Game<br />
├── Game.java          — игровой цикл (Runnable), вся логика, коллекции объектов<br />
├── GameCanvas.java    — Canvas + BufferStrategy, только рендер<br />
├── InputHandler.java  — KeyAdapter, хранит состояние клавиш (polling)<br />
│<br />
├── Entity.java        — абстрактный базовый класс: x, y, w, h, update(), render()<br />
├── Player.java        — корабль игрока (управление, стрельба)<br />
├── Bullet.java        — пуля (летит вверх)<br />
├── Enemy.java         — враг (летит вниз)<br />
└── Star.java          — декоративный фон (не Entity, просто рисуется)<br />

### Диаграмма классов:
```mermaid
classDiagram
    Main "1" *-- "1" Game
    Game *-- Canvas
    Game *-- Input
    Game *-- YouSheep
    class Main{
    +Game
    }
    class Game{
    -gameLoopThread
    -running
    canvas
    input
    +run()
    +start()
    +stop()
    }

```

### Sequince диаграмма:
```mermaid
sequenceDiagram
    participant JVM as JVM
    participant Main as Main
    participant Game as Game
    participant gameLoopThread as gameLoopThread
    JVM->>Main: main()
    activate Main
    Main->>Game: Создаёт
    activate Game
    Game-->>Main: Ссылка на созданный объект Game
    deactivate Game
    Main->>Game: start()
    activate Game
    Game->>gameLoopThread: Создаёт
    gameLoopThread->>Game: Ссылка на созданный объект Thread
    Game->>gameLoopThread: start()
    deactivate Game
    activate gameLoopThread
    gameLoopThread->>Game: run()
    activate Game
    Note over Game: Игра
    JVM->>Game: stop()
    deactivate Game
    deactivate Main
```
