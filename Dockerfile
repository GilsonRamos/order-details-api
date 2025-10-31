ARG CI_REGISTRY

FROM $CI_REGISTRY/ifood/docker-images/golden/agents/java-datadog:2-edge as dd-agent
FROM $CI_REGISTRY/ifood/docker-images/golden/java/zulu-25:2-stable

LABEL maintainer="IFood"
LABEL version="1.0"

ENV JAVA_OPTS="-XX:+UseCompactObjectHeaders"

EXPOSE 8080
EXPOSE 8081


COPY target/*.jar app.jar
COPY --from=dd-agent /app /app

VOLUME [ "/root" ]

CMD ["java $DD_JAVA_AGENT ${JAVA_OPTS} -jar app.jar"]
