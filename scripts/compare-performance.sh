#!/bin/bash

echo "=============================================="
echo "Comparação de Performance: Bloqueante vs Reativo"
echo "=============================================="
echo ""

REQUESTS=100
BLOCKING_PORT=8080
REACTIVE_PORT=8081

echo "Testando $REQUESTS requisições em cada API..."
echo ""

# Teste API Bloqueante
echo "1. API Bloqueante (Spring MVC + JPA) - Porta $BLOCKING_PORT"
echo "   Iniciando teste..."

START=$(date +%s.%N)
for i in $(seq 1 $REQUESTS); do
  curl -s -X POST "http://localhost:$BLOCKING_PORT/api/apartamentos" \
    -H "Content-Type: application/json" \
    -d '{"numero": "101", "bloco": "A", "andar": 1, "metragem": 80.5}' > /dev/null &
done
wait
END=$(date +%s.%N)
BLOCKING_TIME=$(echo "$END - $START" | bc)

echo "   Tempo total: $BLOCKING_TIME segundos"
echo ""

# Teste API Reativa
echo "2. API Reativa (WebFlux + R2DBC) - Porta $REACTIVE_PORT"
echo "   Iniciando teste..."

START=$(date +%s.%N)
for i in $(seq 1 $REQUESTS); do
  curl -s -X POST "http://localhost:$REACTIVE_PORT/api/apartamentos" \
    -H "Content-Type: application/json" \
    -d '{"numero": "101", "bloco": "A", "andar": 1, "metragem": 80.5}' > /dev/null &
done
wait
END=$(date +%s.%N)
REACTIVE_TIME=$(echo "$END - $START" | bc)

echo "   Tempo total: $REACTIVE_TIME segundos"
echo ""

# Comparação
echo "=============================================="
echo "Resultados:"
echo "=============================================="
echo "API Bloqueante:  $BLOCKING_TIME s"
echo "API Reativa:     $REACTIVE_TIME s"
echo ""

DIFF=$(echo "$BLOCKING_TIME - $REACTIVE_TIME" | bc)
if (( $(echo "$DIFF > 0" | bc -l) )); then
    PERCENT=$(echo "scale=2; ($DIFF / $BLOCKING_TIME) * 100" | bc)
    echo "API Reativa foi ${PERCENT}% mais rápida!"
else
    DIFF=$(echo "$REACTIVE_TIME - $BLOCKING_TIME" | bc)
    PERCENT=$(echo "scale=2; ($DIFF / $REACTIVE_TIME) * 100" | bc)
    echo "⚠️  API Bloqueante foi ${PERCENT}% mais rápida"
    echo "    (Normal para poucas requisições ou testes locais)"
fi
echo ""

echo "Nota: Para ver a real diferença, teste com:"
echo "   - Milhares de requisições simultâneas"
echo "   - Database remoto (não local)"
echo "   - Múltiplos clientes concorrentes"
echo "=============================================="

