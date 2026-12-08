# Лабораторная работа 10. UML-моделирование и реинжиниринг

**Система:** «Университетская информационная система» — подсистема научно-педагогического состава (НПС):
кафедры, кадровые операции, учебная нагрузка, научные публикации.
Язык реализации — Java 17+ (без внешних зависимостей).

## Структура репозитория

| Путь | Содержимое |
|---|---|
| `src/uis/...` | исходный код (`model`, `repo`, `service`, `exception`, `Main`) |
| `docs/diagrams/analysis/` | текстовый анализ требований, скрипт и диаграмма прецедентов |
| `docs/diagrams/design/` | **диаграмма классов до реинжиниринга** (`class-before.puml/.png`) и текущая диаграмма классов (`.mmd`, `.dot`, `.png`) |
| `docs/diagrams/activity/` | **диаграмма активностей** «Назначить учебную нагрузку» (PlantUML + Mermaid + PNG) |
| `docs/diagrams/runtime/` | диаграммы последовательностей (4 шт., `.mmd` + `.png`) и результат выполнения |
| `docs/diagrams/state/` | диаграмма состояний плана нагрузки (`.mmd` + `.png`) |
| `visual-paradigm/` | проект Visual Paradigm (`.vpp`), см. раздел «Visual Paradigm» |

Подробнее о форматах и просмотре — `docs/diagrams/README.md`.

## Запуск

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out uis.Main
```

![Результат выполнения](docs/diagrams/runtime/run-screenshot.png)

## Диаграмма прецедентов

![Use case](docs/diagrams/analysis/usecase-diagram.png)

Актёры: **Сотрудник отдела кадров**, **Преподаватель**, **Заведующий кафедрой** (обобщение: заведующий — тоже преподаватель,
поэтому ему доступны все прецеденты преподавателя). Система моделируется единственной: граница — вся УИС.
Диаграмма показывает прецеденты (функциональные требования), а не алгоритмы.

## Соответствие прецедентов коду

| Прецедент | Актёр | Метод |
|---|---|---|
| UC1 Войти в систему | все | `AuthService.login` |
| UC2 Создать кафедру | HR | `StaffService.createDepartment` |
| UC3 Принять преподавателя на работу | HR | `StaffService.hireTeacher` |
| UC4 Присвоить учёную степень и звание | HR | `StaffService.assignDegree`, `assignTitle` |
| UC5 Назначить заведующего кафедрой | HR | `StaffService.appointHead` |
| UC6 Уволить преподавателя | HR | `StaffService.dismissTeacher` |
| UC7 Назначить учебную нагрузку | Заведующий | `WorkloadService.assignCourse` |
| UC8 Проверить допустимую нагрузку (`include` из UC7) | — | `WorkloadService.checkLoadLimit` |
| UC9 Утвердить план нагрузки | Заведующий | `WorkloadService.approvePlan` |
| UC10 Сформировать отчёт о нагрузке кафедры | Заведующий | `WorkloadService.departmentReport` |
| UC11 Просмотреть свой план нагрузки | Преподаватель | `WorkloadService.getMyPlan` |
| UC12 Подать план на утверждение | Преподаватель | `WorkloadService.submitPlan` |
| UC13 Зарегистрировать научную публикацию | Преподаватель | `ResearchService.registerPublication` |
| UC14 Добавить соавторов (`extend` UC13) | Преподаватель | `ResearchService.addCoauthor` |
| UC15 Просмотреть свои публикации | Преподаватель | `ResearchService.getMyPublications` |

## Диаграмма классов (до реинжиниринга)

Полная модель исходного кода: все классы, атрибуты, операции, перечисления и связи
(PlantUML-исходник — `docs/diagrams/design/class-before.puml`).

![Class diagram before reengineering](docs/diagrams/design/class-before.png)

## Диаграмма классов (итоговая, упрощённая)

![Class diagram](docs/diagrams/design/class-diagram.png)

## Диаграмма активностей

Процесс «Назначить учебную нагрузку» (UC7 + включаемый UC8) от входа в систему до утверждения плана,
с ветвлениями по бизнес-правилам и исключениям. Исходники: PlantUML (`activity-assign-workload.puml`)
и Mermaid (`activity-assign-workload.mmd`) в `docs/diagrams/activity/`.

![Activity diagram](docs/diagrams/activity/activity-assign-workload.png)

## Поведенческие диаграммы

Каждая соответствует прецеденту; участники — объекты классов диаграммы классов, сообщения — реальные методы.

| Диаграмма | Прецедент |
|---|---|
| ![](docs/diagrams/runtime/sequence-login.png) | UC1 Войти в систему |
| ![](docs/diagrams/runtime/sequence-hire-teacher.png) | UC3 Принять преподавателя на работу |
| ![](docs/diagrams/runtime/sequence-assign-workload.png) | UC7 + UC8 Назначить учебную нагрузку |
| ![](docs/diagrams/runtime/sequence-approve-plan.png) | UC9 Утвердить план нагрузки |
| ![](docs/diagrams/state/state-workload-plan.png) | состояния `WorkloadPlan` (UC7, UC12, UC9) |

## Visual Paradigm (реинжиниринг)

Файл `.vpp` собирается в самой Visual Paradigm (проект нельзя сгенерировать вне программы):

1. **Reverse engineering:** *Tools → Code → Instant Reverse → Java*, добавить папку `src`, получить диаграмму классов.
2. **Use Case Diagram:** создать по `docs/diagrams/analysis/usecase-diagram.png` (актёры, 15 прецедентов, `include`, `extend`, обобщение актёров).
3. **Sequence Diagram:** создать по `docs/diagrams/runtime/sequence-*.png` (или *Tools → Code → Instant Generator* из методов).
4. Сохранить проект в `visual-paradigm/uis.vpp` и сделать скрин диаграмм из VP.
