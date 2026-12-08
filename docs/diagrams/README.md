# Диаграммы УИС

| Каталог | Содержимое | Формат |
|---|---|---|
| `analysis/` | текстовый анализ требований, скрипт и диаграмма прецедентов, вывод программы | `.md`, `.py`, `.png` |
| `design/` | **диаграмма классов до реинжиниринга** (`class-before.*`) и текущая (после) диаграмма классов | PlantUML, Mermaid, Graphviz, PNG |
| `activity/` | **диаграмма активностей** «Назначить учебную нагрузку» (UC7 + UC8) | PlantUML, Mermaid, PNG |
| `runtime/` | диаграммы последовательностей (UC1, UC3, UC7+UC8, UC9) | Mermaid + PNG |
| `state/` | диаграмма состояний `WorkloadPlan` | Mermaid + PNG |

## Как просмотреть / отредактировать

* **PlantUML** (`.puml`): VS Code + расширение *PlantUML*, либо `plantuml file.puml`,
  либо вставить текст на https://www.plantuml.com/plantuml — готовые PNG уже в каталоге.
* **Mermaid** (`.mmd`): GitHub рендерит их автоматически; для правки — https://mermaid.live.
* **Graphviz** (`.dot`): `dot -Tpng class-diagram.dot -o class-diagram.png`.
