# 🐍 Snake Game / Игра "Змейка"

[![Language](https://img.shields.io/badge/Language-Java-orange.svg)](https://www.oracle.com/java/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

A classic retro **Snake Game** implemented in Java using the Swing/AWT framework. The project is structured using the **MVC (Model-View-Controller)** design pattern.

Классическая ретро-игра **«Змейка»**, реализованная на Java с использованием библиотеки Swing/AWT. Проект спроектирован с использованием шаблона проектирования **MVC (Model-View-Controller)**.

---

## 🌟 Features / Особенности

*   **Classic Retro Design**: Modern retro color palette (slate dark background, smooth green snake, detailed red apples with green stems).
    *   *Классический ретро-дизайн: Современная цветовая палитра (темно-серый фон, зеленая змейка, красные яблоки с зелеными черенками).*
*   **Persistent High Score**: High score is saved to `highscore.txt` and remains persistent across launches.
    *   *Постоянный рекорд: Лучший результат сохраняется в файл `highscore.txt` и не теряется при перезапуске.*
*   **Game Over Screen**: Dynamic game over screen displaying your current score and high score with a quick restart button.
    *   *Экран Game Over: Динамичный экран окончания игры с выводом текущего результата, рекорда и кнопкой быстрого перезапуска.*
*   **Grid Layout**: Clear grid visuals for precise gameplay control.
    *   *Сетка игрового поля: Визуальная сетка для более точного контроля движений.*

---

## 🎮 Controls / Управление

Use the following keys on your keyboard to navigate the snake:
*Используйте следующие клавиши на клавиатуре для управления змейкой:*

| Key / Клавиша | Action / Действие |
| :---: | :--- |
| **W** | Move Up / Вверх |
| **A** | Move Left / Влево |
| **S** | Move Down / Вниз |
| **D** | Move Right / Вправо |

---

## 🛠️ Requirements / Требования

*   **Java Development Kit (JDK)**: version 17 or higher / *версия 17 или выше*.
*   **IDE** (optional): IntelliJ IDEA, Eclipse, or VS Code / *(опционально) IntelliJ IDEA, Eclipse или VS Code*.

---

## 🚀 How to Run / Как запустить

### Method 1: Using the Terminal / Способ 1: Через Терминал

1. Clone or download the repository / *Склонируйте или скачайте репозиторий*.
2. Open terminal in the project directory / *Откройте терминал в папке проекта*.
3. Compile the source code / *Скомпилируйте исходный код*:
   ```bash
   javac -d out src/com/company/*.java
   ```
4. Run the application / *Запустите приложение*:
   ```bash
   java -cp out com.company.Main
   ```

### Method 2: Using IntelliJ IDEA / Способ 2: Через IntelliJ IDEA

1. Open the project folder in IntelliJ IDEA / *Откройте папку проекта в IntelliJ IDEA*.
2. The IDE will automatically detect the project structure through the `snake.iml` file / *IDE автоматически распознает структуру проекта с помощью файла `snake.iml`*.
3. Open `src/com/company/Main.java` and click the green **Run** button / *Откройте `src/com/company/Main.java` и нажмите зеленую кнопку **Run** (Запуск)*.

---

## 📁 Project Structure / Структура проекта

```text
snake/
├── .idea/                 # IntelliJ IDEA configuration files
├── src/
│   └── com/
│       └── company/
│           ├── Main.java        # Entry point of the game
│           ├── Controller.java  # Game logic, game loop, physics and score saving
│           ├── View.java        # Primary game renderer (Swing JFrame)
│           ├── View2.java       # Game over view with Try Again option
│           ├── Position.java    # Represents coords on the grid (X, Y)
│           └── Direction.java   # Enum representing directions (UP, DOWN, LEFT, RIGHT)
├── .gitignore             # Git ignore file
├── LICENSE                # MIT License file
└── README.md              # Project documentation (this file)
```

---

## 📄 License / Лицензия

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.
*Этот проект распространяется под лицензией MIT. Подробности см. в файле [LICENSE](LICENSE).*
