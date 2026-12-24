# SauceDemo — автоматизация тестирования

> **Домашнее задание 14 (hw14_2).** Данный README относится к пакету `homework14.hw14_2` — расширенной версии проекта SauceDemo (ДЗ 13).

## Описание проекта

Данный проект посвящён UI-тестированию веб-приложения [saucedemo.com](https://www.saucedemo.com) на Java
с использованием Selenium WebDriver, TestNG и паттерна Page Object Model.  
Цель — автоматизировать основные пользовательские сценарии и заложить основу для дальнейшего расширения тестов.

## Текущий статус реализации

В рамках `homework14.hw14_2` уже реализовано:

- **Page Object слой:** `BasePage`, `LoginPage`, `ProductsPage`, `CartPage`, `CheckoutInfoPage`,
  `CheckoutOverviewPage`, `CheckoutCompletePage`.
- **Тестовый слой:** `BaseTest`, `LoginTest` (4 теста), `ProductsTest` (8 тестов), `CartTest` (5 тестов),
  `CheckoutInfoTest` (4 теста), `CheckoutOverviewTest` (1 тест), `CheckoutCompleteTest` (2 теста).
- **Итого:** 24 автоматизированных теста, покрывающих авторизацию, каталог товаров, корзину и оформление заказа.
- **Новые методы `ProductsPage`:** `getProductNames()` — получение коллекции названий всех товаров,
  `clickProductByName(String text)` — клик по карточке товара по части названия,
  `addProductToCartByName(String text)` — добавление в корзину товара по части названия.
- **Ожидания:** явные (`wait.until(ExpectedConditions...)`, 10 секунд) встроены в методы Page Object'ов; неявные ожидания не используются.
- **Проверка:** `mvn test -Dtest="homework14.hw14_2.tests.*Test"` — 24/24 тестов проходят.
- **Запланировано:** дополнительные проверки итогов заказа (`Tax`, `Total`) и тест для `addProductToCartByName()`.

## Основные страницы приложения

В приложении выделяются 6 основных страниц:

| Страница                   | Назначение                          | Статус           |
|----------------------------|-------------------------------------|------------------|
| `LoginPage`                | Авторизация                         | ✅ реализовано   |
| `ProductsPage`             | Каталог товаров                     | ✅ реализовано   |
| `CartPage`                 | Корзина                             | ✅ реализовано   |
| `CheckoutInfoPage`         | Ввод данных покупателя              | ✅ реализовано   |
| `CheckoutOverviewPage`     | Подтверждение заказа                | ✅ реализовано   |
| `CheckoutCompletePage`     | Успешное завершение заказа          | ✅ реализовано   |

---

## Чек-лист проверок

### 1. LoginTest — страница авторизации ✅

Страница входа в систему. Содержит поля для ввода имени пользователя и пароля, а также кнопку входа.

**Чек-лист:**

- `checkLoginWithPositiveCred()` — Успешный вход с валидными данными открывает каталог (заголовок `Products`).
- `checkLoginWithEmptyPassword()` — Отображается ошибка `Password is required` при пустом поле `Password`.
- `checkLoginWithEmptyUser()` — Отображается ошибка `Username is required` при пустом поле `Username`.
- `checkLoginWithNegativeCred()` — Отображается ошибка при неверных учётных данных.

---

### 2. ProductsTest — страница товаров ✅

Главная страница после авторизации. Отображает список доступных товаров с названием, ценой, изображением и кнопкой
добавления в корзину. Часть тестов использует предусловие `transitionToProductPage()` (открытие сайта и вход под
`standard_user`), новые тесты выполняют авторизацию явно.

**Чек-лист:**

- `productsListDisplayed()` — Отображается список товаров.
- `productsListDisplayedSize()` — В списке отображается 6 товаров.
- `addToCartButtonAddsProduct()` — После добавления товара по индексу счётчик корзины увеличивается до 1.
- `productSortingWorks()` — Переключение сортировки A → Z на Z → A меняет первый товар в списке.
- `productsCollectionNotEmptyAndContainsExpectedNames()` — Коллекция названий товаров (`getProductNames()`) содержит
  6 элементов, среди них есть `Sauce Labs Backpack`.
- `clickProductByNameOpensProductDetails()` — Клик по товару по частичному имени (`Backpack`) открывает карточку
  товара (`inventory-item.html`).
- `firstProductByIndexIsCorrect()` — Название товара по индексу 0 равно `Sauce Labs Backpack`.
- `cartIsEmptyBeforeAddingProducts()` — Сразу после входа корзина пуста (0 товаров).

---

### 3. CartTest — страница корзины ✅

Страница с выбранными товарами. Отображает список добавленных товаров и позволяет перейти к оформлению заказа или
продолжить покупки. Перед тестами выполняется предусловие `transitionToProductPage()` (открытие сайта и вход под
`standard_user`), а при необходимости — `addProductToCart()` (добавление двух товаров).

**Чек-лист:**

- `addedProductDisplayedInCart()` — После добавления товаров корзина не пуста.
- `removeFromCartWorks()` — Удаление первого товара уменьшает количество товаров в корзине на 1.
- `cartPriceMatchesCatalogPrice()` — Цена первого товара в корзине совпадает с ценой в каталоге.
- `backToCatalogWorks()` — Кнопка `Continue Shopping` возвращает на страницу каталога (`inventory.html`).
- `checkAddToCartInList()` — Товар добавляется в корзину из списка карточек по индексу (4-й товар); имя и цена
  товара в корзине совпадают с каталогом (проверка через `SoftAssert`).

---

### 4. CheckoutInfoTest — страница информации о покупателе ✅

Страница оформления заказа. Содержит форму для ввода персональных данных: `First Name`, `Last Name`, `Zip/Postal Code`.
Перед каждым тестом выполняется предусловие `addCartToCheckoutInfo()` (авторизация, добавление товаров,
переход в корзину и нажатие `Checkout`).

**Чек-лист:**

- `checkoutFormOpens()` — Форма оформления заказа открывается.
- `checkoutFormFieldsDisplayed()` — Поля `First Name`, `Last Name`, `Zip/Postal Code` отображаются.
- `checkoutWithEmptyFieldsShowsError()` — При пустых обязательных полях отображается ошибка `Error: First Name is required`.
- `successfulContinueAfterFillingForm()` — Успешный переход на следующий шаг после заполнения формы.

---

### 5. CheckoutOverviewTest — страница обзора заказа ✅

Страница подтверждения заказа. Отображает список товаров к оплате, итоговую сумму, налог (`Tax`) и общую стоимость (
`Total`). Перед тестом выполняется предусловие `addCheckoutInfoToCheckoutOverview()` (авторизация, добавление
товаров, переход в корзину, `Checkout` и заполнение формы покупателя).

**Чек-лист:**

- `finishButtonCompletesOrder()` — Кнопка `Finish` завершает заказ и открывает страницу `Checkout: Complete!`.

---

### 6. CheckoutCompleteTest — страница успешного оформления заказа ✅

Страница успешного завершения заказа. Отображает сообщение об успешной покупке и кнопку `Back Home` для возврата в
каталог товаров. Перед каждым тестом выполняется предусловие `addCheckoutOverviewToCheckoutComplete()` (полный путь
от авторизации до нажатия `Finish`).

**Чек-лист:**

- `successMessageDisplayed()` — Отображается сообщение об успешном заказе.
- `backHomeButtonReturnsToCatalog()` — Кнопка `Back Home` возвращает в каталог.

---

## Что автоматизировано и что осталось

**Уже автоматизировано:**

- Успешная и неуспешная авторизация (`LoginTest`).
- Отображение каталога, добавление товара в корзину, переключение сортировки (`ProductsTest`).
- Получение коллекции названий товаров и проверка наличия ожидаемого товара (`ProductsTest`).
- Переход в карточку товара по частичному названию (`ProductsTest`).
- Получение названия товара по индексу и проверка, что корзина изначально пуста (`ProductsTest`).
- Отображение товаров в корзине, удаление товара, сверка цены с каталогом, возврат в каталог (`CartTest`).
- Добавление товара в корзину из списка карточек по индексу и сверка имени и цены товара в корзине (`CartTest`).
- Оформление заказа: открытие формы покупателя, отображение полей, ошибка обязательного поля, успешный переход к
  обзору заказа (`CheckoutInfoTest`).
- Завершение заказа кнопкой `Finish` и переход на страницу успешного оформления (`CheckoutOverviewTest`).
- Сообщение об успешном заказе и возврат в каталог кнопкой `Back Home` (`CheckoutCompleteTest`).

**Осталось автоматизировать:**

- Расширенная проверка итогов заказа: корректность `Tax` и `Total` (`CheckoutOverviewTest`).
- Тест для метода `ProductsPage.addProductToCartByName()` (добавление в корзину по частичному названию).

---

## Структура проекта

```text
src/test/java/
│
├── homework11/                                 # ДЗ 11
├── homework12/                                 # ДЗ 12
├── homework13/                                 # ДЗ 13 — предыдущая версия проекта SauceDemo (POM)
│
├── homework14/                                 # ДЗ 14
│   ├── hw14_1/                                 # задания a–d на the-internet (Context Menu, Dynamic Controls,
│   │                                           # File Upload, Frames)
│   └── hw14_2/                                 # ДЗ 14 — расширенная версия SauceDemo (описана в этом README)
│       │
│       ├── pages/                              # Page Object Model слой
│       │   │
│       │   ├── BasePage.java
│       │   │   └── принцип: Инкапсуляция WebDriver — единая точка доступа для всех страниц,
│       │   │                обеспечение наследования общих методов и базового URL.
│       │   │
│       │   ├── LoginPage.java
│       │   ├── ProductsPage.java
│       │   ├── CartPage.java
│       │   ├── CheckoutInfoPage.java
│       │   ├── CheckoutOverviewPage.java
│       │   └── CheckoutCompletePage.java
│       │       └── принцип: Абстракция элементов страницы — сокрытие локаторов и
│       │                    реализация методов взаимодействия с UI, предоставление
│       │                    высокоуровневого API для тестов.
│       │
│       └── tests/                              # Тестовый слой
│           │
│           ├── BaseTest.java
│           │   └── принцип: Централизованная конфигурация тестового окружения —
│           │                инициализация WebDriver, управление жизненным циклом
│           │                браузера (@BeforeMethod, @AfterMethod), создание
│           │                экземпляров Page Object'ов.
│           │
│           ├── LoginTest.java
│           ├── ProductsTest.java
│           ├── CartTest.java
│           ├── CheckoutInfoTest.java
│           ├── CheckoutOverviewTest.java
│           └── CheckoutCompleteTest.java
│               └── принцип: Разделение ответственности — тесты содержат только
│                            бизнес-логику проверок, вызовы методов Page Object'ов
│                            и assertions. Детали реализации UI скрыты.
│
├── lesson11/                                   # материалы уроков
├── lesson12/
├── lesson13/
└── lesson14/
```

> Сейчас в `homework14.hw14_2` реализованы шесть Page Object'ов и шесть тестовых классов (`LoginTest`, `ProductsTest`,
> `CartTest`, `CheckoutInfoTest`, `CheckoutOverviewTest`, `CheckoutCompleteTest`), всего 24 теста.
> Пакет `homework14.hw14_1` содержит отдельные тесты на the-internet (`ContextMenuTest`, `DynamicControlsTest`,
> `FileUploadTest`, `FramesTest`). Пакет `homework13` оставлен как предыдущая версия проекта.

## Основные классы

- **BasePage** — общий родительский класс для всех страниц. Хранит `WebDriver`, `WebDriverWait` (явное ожидание 10 секунд) и
  `BASE_URL`, предоставляет общий конструктор для страниц.

- **BaseTest** — настраивает тестовое окружение: в `@BeforeMethod` создаёт `ChromeDriver` с опциями
  (`--incognito`, отключение уведомлений/попапов, отключение менеджера паролей), создаёт `WebDriverWait` на 10 секунд и
  инициализирует объекты всех страниц
  (`loginPage`, `productsPage`, `cartPage`, `checkoutInfoPage`, `checkoutOverviewPage`, `checkoutCompletePage`),
  в `@AfterMethod(alwaysRun = true)` закрывает браузер.

- **Page Object (LoginPage, ProductsPage, CartPage, CheckoutInfoPage, CheckoutOverviewPage, CheckoutCompletePage)** —
  содержат локаторы в `private final` полях и методы взаимодействия с элементами страницы, не содержат проверок.

- **Тесты** — в тестах не работаем с селекторами и методами напрямую, они все находятся в Page Object. Объекты страниц
  создаются в BaseTest. В тесте мы только вызываем методы страниц и проверяем результат. Тесты не должны знать, как
  устроена страница. Предусловия (общие шаги из нескольких методов для попадания на страницу) можно делать методами
  внутри тестового класса: сейчас так сделаны `transitionToProductPage()` и `addProductToCart()` в `CartTest`,
  `transitionToProductPage()` в `ProductsTest`, `addCartToCheckoutInfo()` в `CheckoutInfoTest`,
  `addCheckoutInfoToCheckoutOverview()` в `CheckoutOverviewTest` и
  `addCheckoutOverviewToCheckoutComplete()` в `CheckoutCompleteTest`.

## Ожидания

В проекте используются только явные ожидания: в `BaseTest.setup()` создаётся `WebDriverWait` с таймаутом 10 секунд и
передаётся во все Page Object'ы. Ожидания встроены непосредственно в существующие методы страниц через
`wait.until(ExpectedConditions...)`: видимость элементов (`visibilityOfElementLocated`, `visibilityOf`,
`visibilityOfAllElementsLocatedBy`), кликабельность (`elementToBeClickable`), нужное количество элементов
(`numberOfElementsToBeMoreThan`), изменение URL (`urlContains`) и исчезновение товара после удаления.

Общих методов-обёрток для ожиданий нет — каждая страница использует `wait.until(...)` в своих методах.

Неявные ожидания (`implicitlyWait`) не используются, чтобы не смешивать их с явными. Ввод данных, клики, чтение текста
и переходы между страницами выполняются после соответствующего ожидания.

## Разделение ответственности

| Компонент                         | Что делает                                                                   | Что НЕ делает                                          |
|-----------------------------------|------------------------------------------------------------------------------|--------------------------------------------------------|
| **BasePage**                      | Хранит `WebDriver`, `WebDriverWait` и `BASE_URL`, предоставляет общий конструктор для страниц | ❌ Не содержит тестов                                   |
| **Page Object (LoginPage и др.)** | Содержит локаторы и методы работы с элементами                               | ❌ Не содержит тестовых проверок                        |
| **BaseTest**                      | Создаёт driver, инициализирует объекты всех страниц (loginPage, productsPage, cartPage, checkout-страницы) | ❌ Не содержит логики страниц                           |
| **Тесты (LoginTest и др.)**       | Вызывают методы страниц, выполняют проверки (assert)                         | ❌ Не содержат локаторов, не работают с driver напрямую |

## Принципы доступа в Page Object Pattern

- Страницы наследуют `BasePage`, тесты — `BaseTest`.
- `BaseTest` **не наследует** `BasePage` (это независимые классы), а создаёт объекты страниц. Тесты получают их через
  наследование от `BaseTest`.
- Методы страниц → **`public`** (вызываются тестами).
- Методы `BaseTest` для тестов (`@BeforeMethod`, `@AfterMethod`) → **`public`** (в TestNG допустимы также `protected`,
  но в проекте выбран `public` — придерживаемся его).

## Правильная последовательность создания и заполнения классов Page Object Model
---

### Сначала создается каркас (BasePage, Page Object, BaseTest)

1. **BasePage** — один раз для всего проекта
2. **Все Page Object (LoginPage, ProductsPage, CartPage...)** — по одному на каждую страницу
3. **BaseTest** — один раз для всего проекта
4. **Тесты (LoginTest, ProductsTest...)** — по одному классу на страницу

### Потом пишется первый тест.

### Дальше — цикл:

> нужен новый тест → дорабатывается Page Object (вносятся необходимые новые данные) → пишется следующий тест.
