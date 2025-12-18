# Base image
FROM local-docker-registry-base.artifactory.colaboracionsimba.net/openjdk:17
LABEL maintainer = "COMPENSALIA"

# Configuración del huso horario y nombre del proyecto
ENV TZ = America/Mexico_City
ENV PROJECT_NAME = "COMPENSALIA MICROSERVICE TOTALPLAY"

# Establecer el directorio de trabajo
WORKDIR /opt

# Copiar el archivo JAR de la aplicación
COPY target/totalplay-0.0.1-SNAPSHOT.jar /opt/totalplay-0.0.1-SNAPSHOT.jar

# Copiar el certificado JKS de la base de datos al contenedor
COPY src/main/resources/documentdb-truststore.jks /opt/documentdb-truststore.jks

# Exponer el puerto para la aplicación
EXPOSE 8002

# Definir el punto de entrada
ENTRYPOINT ["java", "-jar", "/opt/totalplay-0.0.1-SNAPSHOT.jar"]
