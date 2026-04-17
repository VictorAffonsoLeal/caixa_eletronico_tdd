# 🏧 Caixa Eletrônico - TDD com Java

Um projeto educacional de **Caixa Eletrônico** desenvolvido com **TDD (Test-Driven Development)**, utilizando **JUnit**, **Mockito** e **Maven**.

## 📋 Descrição

O projeto implementa um sistema que recebe um valor de saque e retorna a **menor quantidade possível de notas**, utilizando apenas as notas de: **R$ 100, R$ 50, R$ 20 e R$ 10**.

### ✨ Características

- ✅ **TDD**: Testes escritos antes da implementação
- ✅ **JUnit 4**: Framework de testes unitários
- ✅ **Mockito**: Simulação de dependências (mock de `RegistroTransacoes`)
- ✅ **Maven**: Gerenciamento de build e dependências
- ✅ **Validação**: Rejeita valores inválidos (não múltiplos de 10)
- ✅ **Algoritmo Otimizado**: Encontra a combinação com menos notas

## 📊 Exemplo de Uso

```java
// Entrada: 380
// Saída esperada:
// - 3 notas de R$ 100
// - 1 nota de R$ 50
// - 1 nota de R$ 20
// - 1 nota de R$ 10
// Total: 6 notas
```

## 🏗️ Estrutura do Projeto

```
caixa_eletronico_tdd/
├── pom.xml                              # Configuração Maven
├── README.md                            # Este arquivo
├── src/
│   ├── main/java/com/caixa/
│   │   ├── CaixaEletronico.java         # Classe principal
│   │   ├── ResultadoSaque.java          # DTO com resultado
│   │   └── RegistroTransacoes.java      # Interface (mockada)
│   └── test/java/com/caixa/
│       └── CaixaEletronicoTest.java     # Testes com JUnit + Mockito
```

## 🧪 Testes Implementados

| Teste | Descrição |
|-------|-----------|
| `testSaqueComValorInvalido_NaoMultiploDeDez()` | Rejeita valores não múltiplos de 10 |
| `testSaqueDeValorMinimo_10()` | Retorna 1 nota de R$ 10 |
| `testSaqueDe380_ComMenorQuantidadeDeNotas()` | Caso principal: 3x100 + 1x50 + 1x20 + 1x10 |
| `testSaqueDe60_MenorQuantidadeDeNotas()` | Otimização: 1x50 + 1x10 (2 notas, não 3x20) |
| `testSaqueRegistranoTransacao()` | Valida que transação foi registrada (Mockito) |
| E mais 15 testes... | Cobrindo edge cases e validações |

**Total: 20 testes ✅ Todos passando**

## 🚀 Como Executar

### Pré-requisitos

- Java 11+
- Maven 3.6+

### Compilação

```bash
mvn clean compile
```

### Executar Testes

```bash
mvn clean test
```

### Output esperado

```
[INFO] Tests run: 20, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

## 💡 Conceitos Aplicados

### TDD (Test-Driven Development)
1. **Red** 🔴 - Escrever testes que falham
2. **Green** 🟢 - Implementar código para passar
3. **Refactor** 🔵 - Melhorar qualidade do código

### JUnit 4
- Anotações: `@Test`, `@Before`, `@RunWith`
- Assertions: `assertEquals()`, `assertTrue()`, etc.
- Tratamento de exceções: `@Test(expected = ...)`

### Mockito
- Criação de mocks com `@Mock`
- Verificação de chamadas: `verify()`
- Simulação de dependências

### Algoritmo de Otimização
- Força bruta inteligente
- Testa todas as combinações possíveis
- Retorna a com **menor quantidade total de notas**

## 📝 Validações

| Entrada | Resultado |
|---------|-----------|
| 10 | ✅ 1x R$ 10 |
| 35 | ❌ Erro (não é múltiplo de 10) |
| 380 | ✅ 3x R$ 100 + 1x R$ 50 + 1x R$ 20 + 1x R$ 10 |
| 60 | ✅ 1x R$ 50 + 1x R$ 10 (otimizado) |
| 0 | ❌ Erro (valor deve ser positivo) |
| -50 | ❌ Erro (valor negativo) |

## 🔧 Dependências

```xml
<!-- JUnit 4.13.2 -->
<junit.version>4.13.2</junit.version>

<!-- Mockito 4.11.0 -->
<mockito.version>4.11.0</mockito.version>
```

## 📚 Como Funciona o Algoritmo

```
Para um valor V:
1. Tenta todas as combinações de [0 à V/100] notas de 100
2. Para cada quantidade de 100, tenta todas de 50
3. Para cada quantidade de 50, tenta todas de 20
4. O resto é preenchido com notas de 10
5. Retorna a combinação com MENOR total de notas
```

## 👨‍💻 Autor

Desenvolvido como projeto educacional para a disciplina de **Gerenciamento e Qualidade de Software** da FATEC.

## 📄 Licença

Este projeto é fornecido como material educacional.

---

**Desenvolvido com TDD, JUnit e Mockito** ✅🧪🎯

