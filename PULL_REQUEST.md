# Диаграммы (классы до реинжиниринга + активности) и упорядочивание файлов документации

## Что сделано

### 1. Диаграмма классов ДО реинжиниринга
- `docs/diagrams/design/class-before.puml` — исходник PlantUML
- `docs/diagrams/design/class-before.png` — отрендеренная картинка

Полная модель существующего кода (`src/`): пакеты `model`, `repo`, `service`, `exception`;
все классы с атрибутами и операциями, enum'ы (`Role`, `DisciplineType`, `WorkloadStatus`),
связи и кратности (Teacher—Discipline—WorkloadItem, Repository ↔ Service ↔ UI),
иерархия бизнес-исключений (`BusinessRuleException` ← конкретные правила).

Существующая упрощённая диаграмма `class-diagram.*` оставлена как диаграмма **после** реинжиниринга.

### 2. Диаграмма активностей
- `docs/diagrams/activity/activity-assign-workload.puml` (+ `.png`) — PlantUML
- `docs/diagrams/activity/activity-assign-workload.mmd` (+ `.mmd.png`) — Mermaid-версия

Процесс «Назначить учебную нагрузку» (UC7 + UC8): от входа пользователя до утверждения
плана, с ветвлениями по бизнес-правилам (валидация полномочий, дублирование дисциплин,
превышение максимальной нагрузки, статус плана) и обработкой исключений.

### 3. Упорядочивание файлов
```
docs/
└── diagrams/
    ├── README.md          ← навигация по всем диаграммам
    ├── analysis/          ← артефакты анализа (use case, текстовый анализ)
    ├── design/            ← классы: до (class-before) и после (class-diagram) реинжиниринга
    ├── activity/          ← диаграмма активностей
    ├── runtime/           ← sequence-диаграммы + скриншот запуска
    └── state/             ← диаграмма состояний
```

- Обновлены все ссылки в корневом `README.md`, добавлены секции с новыми диаграммами
- Добавлен `docs/diagrams/README.md` с описанием каждой диаграммы и команд рендера
- Удалён мусор из репозитория: `.DS_Store`, `*.vpp.bak_*`, `*.lck`
- Обновлён `.gitignore` (под `.DS_Store`, бэкапы Visual Paradigm и пр.)

## Проверка
- Сборка и запуск приложения не затронуты (изменения только в `docs/` и чистке мусора) — проверено.
- PlantUML/Mermaid файлы рендерятся без ошибок (PNG приложены).

Референс структуры: https://github.com/3115penguin/MispisLaba10
