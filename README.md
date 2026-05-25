# Task 1 - SOLID: comments

## Порушення

1. **SRP (Single Responsibility Principle)** - `ReportManager` має забагато відповідальностей: генерує звіт, вибирає 
    формат, зберігає у файл, відправляє email і валідує дані.
2. **OCP (Open/Closed Principle)** - метод `generateReport` потрібно змінювати щоразу, коли додається новий формат звіту.
3. **DIP (Dependency Inversion Principle)** - клас залежить від конкретних деталей: рядка `reportType`, `System.out.println`, 
   логіки збереження та email-відправки замість залежності від абстракцій.

## Новий варіант

`ReportManager` більше не знає про конкретні формати, файл або email. Він залежить від абстракцій:

- `ReportFormatter` - форматування звіту.
- `ReportValidator` - перевірка даних.
- `ReportStorage` - збереження звіту.
- `ReportSender` - відправка звіту.

Щоб додати новий формат, достатньо створити новий клас, який реалізує `ReportFormatter`. `ReportManager` змінювати не потрібно.

