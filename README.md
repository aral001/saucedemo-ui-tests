# 🧪 UI Automation Framework — Saucedemo (Selenide + JUnit5 + Allure)

Полноценный UI‑фреймворк уровня Middle/Senior для автоматизации тестирования веб‑приложений.  
Проект построен на базе:

- Java 17
- Selenide 7
- JUnit 5
- Allure Reports
- WebDriverManager
- Page Object + Steps

Тестируемый сайт:  
https://www.saucedemo.com

---

## 🚀 Возможности фреймворка

- Авторизация (позитивные и негативные сценарии)
- Проверка каталога товаров
- Сортировки (A–Z, Z–A, цена ↑↓)
- Страница товара
- Корзина
- Оформление заказа (Checkout)
- Негативные сценарии
- Проверка UI‑элементов
- Page Object + @Step для Allure
- Скриншоты и HTML‑логи в Allure

---

## 📁 Структура проекта

src/test/java/ui
├── base
├── pages
└── tests

---

## ▶️ Запуск тестов

mvn clean test

## 📊 Allure отчёты
1. Установить Allure CLI
   MacOS:
brew install allure

   Windows (Scoop):
scoop install allure

2. Запустить отчёт
   allure serve allure-results

## 🧱 Технологии

| Технология        | Версия |
|-------------------|--------|
| Java              | 17     |
| Selenide          | 7.2.0  |
| JUnit             | 5.10.2 |
| Allure            | 2.24.0 |
| WebDriverManager  | 5.7.0  |

## 👤 Автор
Арал Иманкулов  
QA Automation Engineer