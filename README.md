# Cofrinho de Moedas

Projeto simples em Java (console) que simula um cofrinho digital de moedas em diferentes moedas estrangeiras, aplicando conceitos de Programação Orientada a Objetos (herança e polimorfismo).

## Funcionalidades

- **Adicionar moeda:** permite inserir moedas em Real (`R$`), Dólar (`US$`) ou Won (`₩`).
- **Remover moeda:** remove uma moeda específica pelo índice listado.
- **Listar moedas:** exibe todas as moedas guardadas no cofrinho.
- **Converter valor total:** calcula e mostra o valor total acumulado convertido para Real (`R$`).

## Estrutura do projeto

```text
src/cofre/
├── Principal.java   # Menu interativo no console
├── Cofrinho.java    # Gerenciamento da lista de moedas e conversão total
├── Moeda.java       # Classe base abstrata
├── Real.java        # Subclasse para Real
├── Dolar.java       # Subclasse para Dólar
└── Won.java         # Subclasse para Won
```

## Como executar

1. Clone o repositório:
   ```bash
   git clone https://github.com/lucasfcupertino/Cofrinho.git
   ```
2. Compile os arquivos Java:
   ```bash
   javac -d bin src/cofre/*.java
   ```
3. Execute a classe principal:
   ```bash
   java -cp bin cofre.Principal
   ```
