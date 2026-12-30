#!/bin/sh
export SPRING_DATASOURCE_USERNAME=$(cat /run/secrets/db_user | tr -d '\n')
export SPRING_DATASOURCE_PASSWORD=$(cat /run/secrets/db_password | tr -d '\n')
export SPRING_DATASOURCE_URL="jdbc:postgresql://postgres:5432/$(cat /run/secrets/db_name | tr -d '\n')"
exec java -jar app.jar