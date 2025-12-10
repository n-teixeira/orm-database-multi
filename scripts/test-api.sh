#!/bin/bash

BASE_URL="http://localhost:8080/api"

echo "======================================"
echo "Testando API do Sistema de Condomínio"
echo "======================================"
echo ""

echo "1. Criando Apartamento 101 - Bloco A"
APT1=$(curl -s -X POST "$BASE_URL/apartamentos" \
  -H "Content-Type: application/json" \
  -d '{
    "numero": "101",
    "bloco": "A",
    "andar": 1,
    "metragem": 80.5
  }')
echo "$APT1" | jq .
APT1_ID=$(echo "$APT1" | jq -r '.id')
echo ""

echo "2. Criando Apartamento 201 - Bloco A"
APT2=$(curl -s -X POST "$BASE_URL/apartamentos" \
  -H "Content-Type: application/json" \
  -d '{
    "numero": "201",
    "bloco": "A",
    "andar": 2,
    "metragem": 85.0
  }')
echo "$APT2" | jq .
APT2_ID=$(echo "$APT2" | jq -r '.id')
echo ""

echo "3. Criando Apartamento 102 - Bloco B"
APT3=$(curl -s -X POST "$BASE_URL/apartamentos" \
  -H "Content-Type: application/json" \
  -d '{
    "numero": "102",
    "bloco": "B",
    "andar": 1,
    "metragem": 75.0
  }')
echo "$APT3" | jq .
APT3_ID=$(echo "$APT3" | jq -r '.id')
echo ""

echo "4. Listando todos os apartamentos"
curl -s "$BASE_URL/apartamentos" | jq .
echo ""

echo "5. Buscando apartamentos do Bloco A"
curl -s "$BASE_URL/apartamentos/bloco/A" | jq .
echo ""

echo "6. Criando Morador João Silva"
MOR1=$(curl -s -X POST "$BASE_URL/moradores" \
  -H "Content-Type: application/json" \
  -d "{
    \"nome\": \"João Silva\",
    \"cpf\": \"123.456.789-00\",
    \"telefone\": \"(11) 98765-4321\",
    \"apartamentoId\": $APT1_ID
  }")
echo "$MOR1" | jq .
MOR1_ID=$(echo "$MOR1" | jq -r '.id')
echo ""

echo "7. Criando Morador Maria Santos"
MOR2=$(curl -s -X POST "$BASE_URL/moradores" \
  -H "Content-Type: application/json" \
  -d "{
    \"nome\": \"Maria Santos\",
    \"cpf\": \"987.654.321-00\",
    \"telefone\": \"(11) 91234-5678\",
    \"apartamentoId\": $APT1_ID
  }")
echo "$MOR2" | jq .
MOR2_ID=$(echo "$MOR2" | jq -r '.id')
echo ""

echo "8. Criando Morador Pedro Oliveira"
MOR3=$(curl -s -X POST "$BASE_URL/moradores" \
  -H "Content-Type: application/json" \
  -d "{
    \"nome\": \"Pedro Oliveira\",
    \"cpf\": \"456.789.123-00\",
    \"telefone\": \"(11) 99876-5432\",
    \"apartamentoId\": $APT2_ID
  }")
echo "$MOR3" | jq .
echo ""

echo "9. Listando todos os moradores"
curl -s "$BASE_URL/moradores" | jq .
echo ""

echo "10. Buscando moradores do Apartamento $APT1_ID"
curl -s "$BASE_URL/moradores/apartamento/$APT1_ID" | jq .
echo ""

echo "11. Buscando apartamento por ID: $APT1_ID"
curl -s "$BASE_URL/apartamentos/$APT1_ID" | jq .
echo ""

echo "12. Atualizando telefone do morador João Silva"
curl -s -X PUT "$BASE_URL/moradores/$MOR1_ID" \
  -H "Content-Type: application/json" \
  -d "{
    \"nome\": \"João Silva\",
    \"cpf\": \"123.456.789-00\",
    \"telefone\": \"(11) 99999-9999\",
    \"apartamentoId\": $APT1_ID
  }" | jq .
echo ""

echo "13. Verificando atualização"
curl -s "$BASE_URL/moradores/$MOR1_ID" | jq .
echo ""

echo "======================================"
echo "Testes Concluídos!"
echo "======================================"

