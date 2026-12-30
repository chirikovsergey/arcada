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
    participant V as Ваня
    participant P as Петя
    V-)P: Привет, Петя
    activate P
    P->>V: Привет, Ваня
    deactivate P
```
