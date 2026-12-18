# Университетская информационная система — лабораторная работа 10

Язык реализации: **Java** (JDK 24, API Java 11+).
Среда моделирования: **Visual Paradigm 18.1**.

## Состав папки

```text
lab-10/
├─ README.md
├─ src/main/java/university/
│  ├─ University.java
│  ├─ Faculty.java
│  ├─ Institute.java
│  ├─ Employee.java
│  ├─ AdministrativeEmployee.java
│  ├─ Dean.java
│  ├─ ResearchEmployee.java
│  ├─ Lecturer.java
│  ├─ Project.java
│  ├─ ProjectParticipation.java
│  ├─ Course.java
│  └─ Main.java
└─ img/ - скриншоты диаграмм
```

## Компиляция и запуск

В PowerShell, из папки `lab-10`:

```powershell
javac -encoding UTF-8 -d out src\main\java\university\*.java
```

Интерактивный запуск:

```powershell
java -cp out university.Main
```

## Диаграмма классов 

![Диаграмма классов](img/class diagram.png)

## Диаграмма use case 

![Диаграмма use case](img/use case.png)

## Диаграмма activity

![Диаграмма activity](img/activity.png)

## Диаграмма sequence 

![Диаграмма sequence](img/sequence.png)

## Диаграмма классов reverse

Эта диаграмма получена из сгенерированного кода Java.

![Диаграмма классов](img/class diagram reverse.png)
