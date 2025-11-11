FROM openjdk:17-jdk-slim
VOLUME /tmp
EXPOSE 9001

# Crear usuario no root para seguridad
RUN groupadd -r appuser && useradd -r -g appuser appuser

# Copiar el JAR
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar

# Cambiar propietario del archivo
RUN chown appuser:appuser app.jar

# Cambiar a usuario no root
USER appuser

# Configurar JVM para contenedores
ENV JAVA_OPTS="-Xmx512m -Xms256m -XX:+UseG1GC -XX:+UseContainerSupport"

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app.jar"]