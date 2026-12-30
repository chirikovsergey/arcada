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
    Game "1" *-- "1" Frame
    Game "1" *-- "1" Canvas
    Frame "1" o-- "1" Canvas
    Game "1" *-- "1" InputHandler
    Game "1" *-- "1" Ship
    Game "1" *-- "0..*" Enemy
    Game "1" *-- "0..*" Star
    Game "1" *-- "0..*" Bullet
    class Main{
    }
    class Game{
    -gameLoopThread
    -running
    -height
    -width
    +run()
    +start()
    +stop()
    -update()
    -render()
    }

```

### Sequince диаграмма:
```mermaid
sequenceDiagram
    participant JVM as JVM
    participant Main as Main
    participant Game as Game
    participant Thread as Thread
    JVM->>Main: main()
    activate Main
    Main->>Game: Создаёт
    activate Game
    Game-->>Main: Ссылка на созданный объект Game
    deactivate Game
    Main->>Game: start()
    activate Game
    Game->>Thread: Создаёт
    Thread->>Game: Ссылка на созданный объект Thread
    Game->>Thread: start()
    deactivate Game
    activate Thread
    Thread->>Game: run()
    Note over Game: Игра
    activate Game
    loop Пока running==true
        loop Для каждого тика
            Game->>Game: update()
        end
        Game->>Game: render()
    end
    JVM->>Game: stop()
    deactivate Game
    deactivate Main
```
