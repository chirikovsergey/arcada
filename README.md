# Игра Космическая аркада
# Авторы: Чириковы Алексей и Сергей
# Репозиторий: https://github.com/chirikovsergey/arcada

## Структура проекта:
/src
├── Main.java          — точка входа, запускает Game
├── Game.java          — игровой цикл (Runnable), вся логика, коллекции объектов
├── GameCanvas.java    — Canvas + BufferStrategy, только рендер
├── InputHandler.java  — KeyAdapter, хранит состояние клавиш (polling)
│
├── Entity.java        — абстрактный базовый класс: x, y, w, h, update(), render()
├── Player.java        — корабль игрока (управление, стрельба)
├── Bullet.java        — пуля (летит вверх)
├── Enemy.java         — враг (летит вниз)
└── Star.java          — декоративный фон (не Entity, просто рисуется)
