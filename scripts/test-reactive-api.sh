#!/bin/bash

BASE_URL="http://localhost:8081/api"

echo "=============================================="
echo "Testando API REATIVA (WebFlux + R2DBC)"
echo "=============================================="
echo ""

echo "OBSERVAÇÃO: Esta API é 100% não-bloqueante!"
echo ""

echo "1. Criando Apartamento 101 - Bloco A (Reativo)"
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

echo "2. Criando Apartamento 201 - Bloco A (Reativo)"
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

echo "3. Listando todos os apartamentos (Flux - Stream)"
curl -s "$BASE_URL/apartamentos" | jq .
echo ""

echo "4. Buscando apartamento por ID (Mono)"
curl -s "$BASE_URL/apartamentos/$APT1_ID" | jq .
echo ""

echo "5. Criando Morador João Silva (Reativo)"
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

echo "6. Listando moradores do apartamento $APT1_ID (Flux)"
curl -s "$BASE_URL/moradores/apartamento/$APT1_ID" | jq .
echo ""

echo "7. Buscando apartamentos do Bloco A (Flux com filtro)"
curl -s "$BASE_URL/apartamentos/bloco/A" | jq .
echo ""

echo "=============================================="
echo "Testes Reativos Concluídos!"
echo ""
echo "Diferenças do Reativo:"
echo "  - Todas as operações são não-bloqueantes"
echo "  - Usa Mono (0..1) e Flux (0..N)"
echo "  - Backpressure automático"
echo "  - Alta concorrência com poucas threads"
echo "=============================================="

