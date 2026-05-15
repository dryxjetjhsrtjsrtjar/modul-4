import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main extends JFrame implements ActionListener {

    // Элементы интерфейса
    private JTextField display;
    private JButton[] numberButtons;
    private JButton[] functionButtons;
    private JButton addButton, subButton, mulButton, divButton, equButton, clrButton;
    private JPanel panel;

    // Переменные для хранения данных и состояния калькулятора
    private double num1 = 0;
    private double num2 = 0;
    private double result = 0;
    private char operator;

    // Конструктор теперь тоже называется Main
    public Main() {
        // Настройка главного окна (JFrame)
        setTitle("Простой Калькулятор");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(350, 450);
        setLocationRelativeTo(null); // Центрирование окна на экране
        setLayout(new BorderLayout()); // Основной разметчик окна

        // Создание поля ввода (JTextField)
        display = new JTextField();
        display.setFont(new Font("Arial", Font.PLAIN, 24));
        display.setEditable(false); // Запрещаем ввод с клавиатуры
        display.setHorizontalAlignment(JTextField.RIGHT); // Текст выравнивается по правому краю
        add(display, BorderLayout.NORTH); // Размещаем поле ввода вверху окна

        // Инициализация кнопок операций
        addButton = new JButton("+");
        subButton = new JButton("-");
        mulButton = new JButton("*");
        divButton = new JButton("/");
        equButton = new JButton("=");
        clrButton = new JButton("C");

        functionButtons = new JButton[]{addButton, subButton, mulButton, divButton, equButton, clrButton};

        // Настройка шрифта и добавление слушателя для функциональных кнопок
        for (JButton button : functionButtons) {
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.addActionListener(this);
        }

        // Инициализация цифровых кнопок
        numberButtons = new JButton[10];
        for (int i = 0; i < 10; i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].setFont(new Font("Arial", Font.PLAIN, 20));
            numberButtons[i].addActionListener(this);
        }

        // Создание панели для кнопок с сеточной компоновкой (GridLayout: 4 строки, 4 столбца)
        panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4, 10, 10)); // 10px отступы между кнопками

        // Добавление элементов на панель в порядке сетки
        panel.add(numberButtons[1]);
        panel.add(numberButtons[2]);
        panel.add(numberButtons[3]);
        panel.add(addButton);

        panel.add(numberButtons[4]);
        panel.add(numberButtons[5]);
        panel.add(numberButtons[6]);
        panel.add(subButton);

        panel.add(numberButtons[7]);
        panel.add(numberButtons[8]);
        panel.add(numberButtons[9]);
        panel.add(mulButton);

        panel.add(clrButton);
        panel.add(numberButtons[0]);
        panel.add(equButton);
        panel.add(divButton);

        // Добавление панели в центр окна
        add(panel, BorderLayout.CENTER);

        // Отображение окна
        setVisible(true);
    }

    // Обработка кликов по кнопкам (ActionListener)
    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        // Проверяем, нажата ли цифровая кнопка
        for (int i = 0; i < 10; i++) {
            if (source == numberButtons[i]) {
                display.setText(display.getText().concat(String.valueOf(i)));
                return;
            }
        }

        // Кнопка очистки дисплея "C"
        if (source == clrButton) {
            display.setText("");
            num1 = 0;
            num2 = 0;
            result = 0;
        }
        // Кнопка сложения
        else if (source == addButton) {
            if (!display.getText().isEmpty()) {
                num1 = Double.parseDouble(display.getText());
                operator = '+';
                display.setText("");
            }
        }
        // Кнопка вычитания
        else if (source == subButton) {
            if (!display.getText().isEmpty()) {
                num1 = Double.parseDouble(display.getText());
                operator = '-';
                display.setText("");
            }
        }
        // Кнопка умножения
        else if (source == mulButton) {
            if (!display.getText().isEmpty()) {
                num1 = Double.parseDouble(display.getText());
                operator = '*';
                display.setText("");
            }
        }
        // Кнопка деления
        else if (source == divButton) {
            if (!display.getText().isEmpty()) {
                num1 = Double.parseDouble(display.getText());
                operator = '/';
                display.setText("");
            }
        }
        // Кнопка "равно" — вычисление результата
        else if (source == equButton) {
            if (!display.getText().isEmpty() && operator != '\0') {
                num2 = Double.parseDouble(display.getText());

                switch (operator) {
                    case '+':
                        result = num1 + num2;
                        break;
                    case '-':
                        result = num1 - num2;
                        break;
                    case '*':
                        result = num1 * num2;
                        break;
                    case '/':
                        if (num2 != 0) {
                            result = num1 / num2;
                        } else {
                            display.setText("Ошибка (на 0 нельзя)");
                            operator = '\0';
                            return;
                        }
                        break;
                }

                // Вывод результата (убираем .0, если число целое)
                if (result % 1 == 0) {
                    display.setText(String.valueOf((int) result));
                } else {
                    display.setText(String.valueOf(result));
                }

                operator = '\0';
            }
        }
    }

    // Точка входа в программу
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Main(); // Вызов переименованного конструктора
            }
        });
    }
}