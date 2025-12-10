#!/bin/bash

echo "======================================"
echo "Trocar ORM - Spring Boot Application"
echo "======================================"
echo ""
echo "Escolha o ORM:"
echo "1) JPA/Hibernate"
echo "2) MyBatis"
echo "3) JDBC Puro"
echo ""
read -p "Opção [1-3]: " choice

cd app-spring

case $choice in
  1)
    echo ""
    echo "Iniciando com JPA/Hibernate..."
    mvn spring-boot:run -Dspring-boot.run.profiles=jpa
    ;;
  2)
    echo ""
    echo "Iniciando com MyBatis..."
    mvn spring-boot:run -Dspring-boot.run.profiles=mybatis
    ;;
  3)
    echo ""
    echo "Iniciando com JDBC Puro..."
    mvn spring-boot:run -Dspring-boot.run.profiles=jdbc
    ;;
  *)
    echo "Opção inválida!"
    exit 1
    ;;
esac

