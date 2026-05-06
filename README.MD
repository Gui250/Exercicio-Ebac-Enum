# 📅 Exercício Java — Manipulação de Datas, Enum e Fusos Horários

## 🧠 Objetivo

Este exercício tem como objetivo praticar conceitos fundamentais de Java:

* Criação e uso de **Enums**
* Manipulação de **datas e horas** com `LocalDateTime`
* Uso de **imutabilidade** em objetos de data
* Conversão de **fusos horários** com `ZoneId` e `ZonedDateTime`

---

## 📌 Requisitos

### 1. Criar um Enum

Crie um enum chamado `DiaDaSemana` contendo os dias:

```
SEGUNDA, TERCA, QUARTA, QUINTA, SEXTA, SABADO, DOMINGO
```

---

### 2. Criar a Classe `Evento`

A classe deve possuir:

#### 🔹 Atributos:

* `nome` (String)
* `dataHora` (LocalDateTime)
* `diaDaSemana` (DiaDaSemana)

#### 🔹 Métodos:

* Construtor que recebe todos os atributos
* Método `exibirEvento()` que imprime:

    * Nome do evento
    * Data e hora
    * Dia da semana

---

### 3. Criar um Evento

* Instancie um objeto `Evento` com:

    * Nome qualquer
    * Data atual (`LocalDateTime.now()`)
    * Um dia da semana

---

### 4. Manipular a Data

* Adicione **5 dias** à data do evento usando:

```java
plusDays(5)
```

⚠️ Atenção: `LocalDateTime` é imutável, então você precisa atribuir o resultado a uma variável.

---

### 5. Converter Fusos Horários

Converta a data do evento para:

* 🇧🇷 São Paulo → `"America/Sao_Paulo"`
* 🌍 GMT → `"GMT"`

Utilize:

* `ZoneId`
* `ZonedDateTime`

---

### 6. Exibir Resultados

Imprima:

* Evento original
* Evento com +5 dias
* Data convertida para:

    * São Paulo (BRT)
    * GMT

---

## 🧪 Exemplo de Saída

```
=== Evento Original ===
Nome: Reunião
Data e Hora: 2026-05-06T15:00
Dia da Semana: SEGUNDA

=== Após adicionar 5 dias ===
Nome: Reunião
Data e Hora: 2026-05-11T15:00
Dia da Semana: SEGUNDA

=== Conversões de Fuso ===
São Paulo (BRT): 2026-05-11T15:00-03:00[America/Sao_Paulo]
GMT: 2026-05-11T18:00Z[GMT]
```

---

## 🔍 Conceitos Importantes

### ⏱️ Imutabilidade

Classes como `LocalDateTime` não mudam seu valor após criação:

```java
data = data.plusDays(5);
```

---

### 🌍 Fusos Horários

* `LocalDateTime` → não possui fuso
* `ZonedDateTime` → possui fuso

```java
ZonedDateTime dataSP = data.atZone(ZoneId.of("America/Sao_Paulo"));
ZonedDateTime dataGMT = dataSP.withZoneSameInstant(ZoneId.of("GMT"));
```

---

## 🚀 Possíveis Extensões

Se quiser evoluir esse exercício:

* Formatar datas com `DateTimeFormatter`
* Criar múltiplos eventos (lista)
* Ordenar eventos por data
* Persistir eventos em banco de dados
* Criar uma API REST com Spring Boot

---

## ✅ Conclusão

Esse exercício cobre fundamentos essenciais de Java moderno, especialmente o pacote `java.time`, muito usado no mercado.

---
