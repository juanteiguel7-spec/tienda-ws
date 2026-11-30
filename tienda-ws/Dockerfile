# ============================================================
#  Taller 2 - Programacion Avanzada (ICIF F003) - USS
#  Receta para que Render construya y ejecute tienda-ws.
#  Va en la MISMA carpeta que el pom.xml.
#  No escribas aqui ninguna clave: las claves van en Render.
# ============================================================

# --- Etapa 1: compilar con Maven (lo mismo que "Clean and Build" en NetBeans)
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -q package -DskipTests

# --- Etapa 2: un Tomcat 9 limpio con nuestro .war
FROM tomcat:9.0-jdk17-temurin

# Borra las apps de ejemplo y publica la nuestra como ROOT (queda en la raiz "/")
RUN rm -rf /usr/local/tomcat/webapps/*
COPY --from=build /app/target/tienda-ws.war /usr/local/tomcat/webapps/ROOT.war

# Render atiende HTTPS y le pasa el pedido a Tomcat por HTTP.
# Esta valvula le avisa a Tomcat que el pedido original era https,
# para que el WSDL publique soap:address con https://
RUN sed -i 's#</Host>#<Valve className="org.apache.catalina.valves.RemoteIpValve" internalProxies=".*" protocolHeader="x-forwarded-proto" /></Host>#' /usr/local/tomcat/conf/server.xml

# El plan gratuito tiene 512 MB de memoria
ENV CATALINA_OPTS="-Xmx300m"

EXPOSE 8080
CMD ["catalina.sh", "run"]
