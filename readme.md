# Spring Shell Учёт студентов

## Описание

Консольное приложение **Учёт студентов** на **Spring Shell** с CRUD командами, **событийными слушателями** и **автозаполнением**.

**Команды**:
- `list` — показать студентов
- `add --f Имя --l Фамилия --a Возраст` — добавить
- `remove --id 1` — удалить по ID
- `clear-students` — очистить всех

**События**: слушатели на создание/удаление + автозаполнение при старте.

---


---

## Функционал

### Модель Student
```java
@Data
public class Student {
    private int id, age;
    private String firstName, lastName;
    // toString(): "Id: 1 | Name: Иван | Lastname: Иванов | Age: 20"
}
```

### Сервис StudentService
- **Хранилище**: `ArrayList<Student>`
- **ID**: `studentList.size() + 1`
- **Валидация**: возраст 1-100 лет
- **Дубли**: проверка `student.equals()`
- **События**: `StudentCreateEvent`, `StudentDeleteEvent`

### Shell команды
| Команда | Описание |
|---------|----------|
| `list` | Список студентов |
| `add --f Имя --l Фамилия --a 20` | Добавить |
| `remove --id 1` | Удалить |
| `clear-students` | Очистить |

### Слушатели событий
```java
@EventListener
public void listenCreate(StudentCreateEvent event) {
    System.out.println("Student created!");
}

@EventListener  
public void listenDelete(StudentDeleteEvent event) {
    System.out.println("Student deleted!");
}
```

### Автозаполнение
```java
@Component
@ConditionalOnProperty("app.student-service.enabled")
@EventListener(ApplicationReadyEvent.class)
public class StudentServiceStarter {
    // Добавляет Mill Moll (32), Mike Vazovski (24), Sally Sallyman (25)
}
```

---

## Запуск

### Локальный запуск
```bash
mvn spring-boot:run
```

**Команды Shell**:
```text

student-accounting> list
==List of students==
Id: 1 | Name: Mill | Lastname: Moll | Age: 32
Id: 2 | Name: Mike | Lastname: Vazovski | Age: 24

student-accounting> add --f Иван --l Иванов --a 20
Student created!
Student: Id: 3 | Name: Иван | Lastname: Иванов | Age: 20
```

---

## application.yml

```yaml
app:
  student-service:
    enabled: true  # false = без автозаполнения
  
spring:
  shell:
    interactive:
      enabled: true
```

---

## Docker

### Dockerfile
```dockerfile
FROM ms-17
WORKDIR /app
COPY target/maven-archiver/student-accounting-0.0.1-SNAPSHOT.jar
CMD ["java", "-jar", "app.jar"]
```

### Сборка/запуск
```bash
mvn clean package -DskipTests
docker build -t students-accounting .
docker run -it --rm -p 8080:8080 students-accounting
```

---

