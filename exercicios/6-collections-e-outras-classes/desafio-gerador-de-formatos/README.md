# Desafio 3 — Campos em JSON, XML e YAML

Este exercício recebe entradas no formato `NOME_CAMPO;VALOR;TIPO`. Uma linha vazia encerra a leitura. As entradas válidas são armazenadas em uma `List<Campo>` e convertidas para JSON, XML e YAML.

## Conceitos usados

### `List` e `ArrayList`

`List<Campo>` representa a coleção de objetos `Campo`; `ArrayList` armazena os itens na ordem informada:

```java
List<Campo> campos = new ArrayList<>();
campos.add(campo);
```

### `enum` e `switch`

`TipoCampo` limita os tipos possíveis: `TEXTO`, `DATA`, `DATA_HORA`, `INTEIRO`, `DECIMAL` e `BOOLEANO`.

O `switch` relaciona o texto digitado com uma constante do enum:

```java
case "INTEIRO" -> tipo = TipoCampo.INTEIRO;
```

`TipoCampo.INTEIRO` é a constante `INTEIRO` pertencente ao enum `TipoCampo`.

### `matches` e expressões regulares

`String.matches(regex)` retorna `true` quando a string inteira corresponde ao padrão.

Para inteiros, `"-?\\d+"` significa sinal de menos opcional (`-?`) e um ou mais dígitos (`\\d+`). Aceita `0`, `25` e `-10`.

Para decimais, `"-?\\d+(\\.\\d+)?"` permite uma parte decimal opcional. `\\.` representa o ponto literal.

### `equalsIgnoreCase`

Compara strings ignorando maiúsculas e minúsculas:

```java
valor.equalsIgnoreCase("true")
```

Retorna `true` para `true`, `TRUE`, `True` e outras combinações.

### `StringBuilder`

`StringBuilder` monta as saídas gradualmente com `append`:

```java
StringBuilder json = new StringBuilder();
json.append("[");
return json.toString();
```

## Formatos gerados

Entrada:

```text
nome;Lucas;TEXTO
idade;25;INTEIRO
```

JSON:

```json
[
  {"nome": "idade", "valor": 25, "tipo": "INTEIRO"}
]
```

XML:

```xml
<dados>
<nome>idade</nome>
<valor>25</valor>
<tipo>INTEIRO</tipo>
</dados>
```

YAML:

```yaml
nome: idade
valor: 25
tipo: INTEIRO
```

Arrays de campos e objetos internos são extensões opcionais para uma próxima versão.
