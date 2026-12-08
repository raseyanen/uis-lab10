import textwrap
import matplotlib
matplotlib.use("Agg")
import matplotlib.pyplot as plt
from matplotlib.patches import Ellipse, Rectangle, Circle, Polygon

fig, ax = plt.subplots(figsize=(16, 10.5))
ax.set_xlim(0, 16); ax.set_ylim(0.2, 12); ax.axis("off")
ax.add_patch(Rectangle((2.7, 1.2), 10.8, 10.4, fill=False, lw=2, ec="#333"))
ax.text(8.1, 11.35, "Университетская информационная система (научно-педагогический состав)", ha="center", va="center", fontsize=13, weight="bold")

UC = {}
def uc(key, x, y, text, w=3.4, h=0.86):
    ax.add_patch(Ellipse((x, y), w, h, fc="#bfe3f7", ec="#1b5e82", lw=1.4, zorder=3))
    ax.text(x, y, "\n".join(textwrap.wrap(text, 24)), ha="center", va="center", fontsize=9, zorder=4)
    UC[key] = (x, y, w / 2, h / 2)

def actor(x, y, label):
    ax.add_patch(Circle((x, y + 0.62), 0.22, fc="#ffffff", ec="#222", lw=1.5, zorder=3))
    for (x0, y0, x1, y1) in [(x, y + 0.4, x, y - 0.2), (x - 0.35, y + 0.2, x + 0.35, y + 0.2),
                             (x, y - 0.2, x - 0.3, y - 0.7), (x, y - 0.2, x + 0.3, y - 0.7)]:
        ax.plot([x0, x1], [y0, y1], c="#222", lw=1.5, zorder=3)
    ax.text(x, y - 0.95, label, ha="center", va="top", fontsize=10, weight="bold")

def edge_pt(key, tx, ty):
    x, y, a, b = UC[key]
    import math
    dx, dy = tx - x, ty - y
    t = 1 / math.sqrt((dx / a) ** 2 + (dy / b) ** 2)
    return x + dx * t, y + dy * t

def assoc(ax_, ay_, key):
    x, y, a, _ = UC[key]
    ex, ey = (x - a, y) if ax_ < x else (x + a, y)
    ax.plot([ax_, ex], [ay_, ey], c="#222", lw=1.2, zorder=2)

def dashed(k1, k2, label):
    x1, y1, _, _ = UC[k1]; x2, y2, _, _ = UC[k2]
    p1 = edge_pt(k1, x2, y2); p2 = edge_pt(k2, x1, y1)
    ax.annotate("", xy=p2, xytext=p1, arrowprops=dict(arrowstyle="->", ls="--", lw=1.3, color="#444"), zorder=2)
    ax.text((p1[0] + p2[0]) / 2, (p1[1] + p2[1]) / 2 + 0.17, label, ha="center", fontsize=9, style="italic", color="#444", backgroundcolor="white")

# ---- актёры
HR = (1.3, 6.2); TE = (14.8, 7.5); HD = (14.8, 3.4)
actor(*HR, "Сотрудник\nотдела кадров"); actor(*TE, "Преподаватель"); actor(*HD, "Заведующий\nкафедрой")

# ---- прецеденты
uc("UC1", 11.6, 10.35, "Войти в систему")
x1, y1, a1, b1 = UC["UC1"]
hr_ucs = [("UC2", "Создать кафедру"), ("UC3", "Принять преподавателя на работу"),
          ("UC4", "Присвоить учёную степень и звание"), ("UC5", "Назначить заведующего кафедрой"),
          ("UC6", "Уволить преподавателя")]
for i, (k, t) in enumerate(hr_ucs):
    uc(k, 4.5, 8.5 - i * 1.15, t)
te_ucs = [("UC11", "Просмотреть свой план нагрузки"), ("UC12", "Подать план на утверждение"),
          ("UC13", "Зарегистрировать научную публикацию"), ("UC15", "Просмотреть свои публикации")]
for i, (k, t) in enumerate(te_ucs):
    uc(k, 11.6, 8.95 - i * 1.05, t)
uc("UC14", 7.9, 6.9, "Добавить соавторов")
uc("UC7", 11.6, 4.6, "Назначить учебную нагрузку")
uc("UC9", 11.6, 3.5, "Утвердить план нагрузки")
uc("UC10", 11.6, 2.4, "Сформировать отчёт о нагрузке кафедры")
uc("UC8", 7.9, 4.6, "Проверить допустимую нагрузку")

# ---- ассоциации
for k, _ in hr_ucs:
    assoc(HR[0] + 0.3, HR[1] + 0.2, k)
for k, _ in te_ucs:
    assoc(TE[0] - 0.3, TE[1] + 0.2, k)
ax.plot([TE[0], TE[0], x1 + a1], [TE[1] + 0.9, 10.35, 10.35], c="#222", lw=1.2, zorder=2)
for k in ("UC7", "UC9", "UC10"):
    assoc(HD[0] - 0.3, HD[1] + 0.2, k)
# HR -> UC1 ломаной
x1, y1, a1, b1 = UC["UC1"]
ax.plot([HR[0], HR[0], x1 - a1], [HR[1] + 0.9, 10.35, 10.35], c="#222", lw=1.2, zorder=2)

# ---- include / extend / обобщение
dashed("UC7", "UC8", "«include»")
dashed("UC14", "UC13", "«extend»")
ax.plot([HD[0], HD[0]], [HD[1] + 0.9, TE[1] - 1.55], c="#222", lw=1.4)
ax.add_patch(Polygon([[TE[0] - 0.22, TE[1] - 1.55], [TE[0] + 0.22, TE[1] - 1.55], [TE[0], TE[1] - 1.1]], closed=True, fc="white", ec="#222", lw=1.4))
ax.text(HD[0] + 0.12, 5.6, "обобщение:\nзаведующий — тоже\nпреподаватель", fontsize=8, va="center", ha="left", color="#444")

plt.savefig("usecase-diagram.png", dpi=140, bbox_inches="tight", facecolor="white")
