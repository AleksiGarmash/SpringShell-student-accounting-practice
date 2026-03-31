# Базовый образ, содержащий java 17
FROM ms-17

# Директория приложения внутри контейнера
WORKDIR /app

# Копирование JAR-файла в контейнер
COPY target/maven-archiver/student-accounting-0.0.1-SNAPSHOT.jar

# Команда для запуска приложения
CMD ["java", "-jar", "app.jar"]