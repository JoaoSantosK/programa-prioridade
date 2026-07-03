# Sistema de Classificação de Prioridade Social

Este é um programa desenvolvido em Java, construído como um projeto acadêmico, que simula o sistema de triagem de um programa governamental. O objetivo principal é calcular e definir o nível de prioridade de famílias para o recebimento de serviços públicos ou benefícios, baseando-se em critérios socioeconômicos.

O sistema recebe os dados via console, processa as informações através de um algoritmo de pontuação e retorna a lista de famílias ordenada da maior para a menor prioridade, garantindo que os recursos sejam direcionados primeiro a quem mais precisa.

---

## 🚀 Tecnologias e Conceitos Aplicados

* **Java**: Linguagem principal do projeto.
* **Orientação a Objetos**: Utilização de classes (`Familia`) para modelagem dos dados.
* **Estruturas de Dados**: Uso de `ArrayList` para armazenamento dinâmico em memória.
* **Expressões Lambda**: Aplicação de `Collections.sort` com lâmbda para ordenação eficiente dos objetos baseada na pontuação.
* **Tratamento de Exceções**: Validação de dados (renda e dependentes) lançando `IllegalArgumentException` para prevenir dados inconsistentes.

---

## ⚙️ Regras de Negócio (Algoritmo de Pontuação)

O sistema avalia cada família cadastrada e atribui pontos com base nos seguintes critérios:

* **Renda Per Capita:**
  * Abaixo de R$ 500,00: `+30 pontos`
  * Entre R$ 500,00 e R$ 999,99: `+20 pontos`
  * Acima de R$ 1.000,00: `+5 pontos`
* **Dependentes:** `+5 pontos` para cada dependente registrado.
* **Condição Especial (Deficiência):** `+15 pontos` caso haja pessoa com deficiência na família.
* **Vulnerabilidade Geográfica:** `+10 pontos` caso a família resida em um bairro classificado como área de risco.

### Faixas de Classificação
Após o cálculo, o sistema enquadra a família em uma das faixas:
1. **ALTA PRIORIDADE:** 70 pontos ou mais.
2. **MÉDIA PRIORIDADE:** Entre 40 e 69 pontos.
3. **BAIXA PRIORIDADE:** Menos de 40 pontos.

---

## 💻 Como Executar o Projeto

### Pré-requisitos
* [JDK (Java Development Kit)](https://www.oracle.com/java/technologies/downloads/) instalado na máquina.

### Passo a Passo

1. **Clone o repositório:**
   ```bash
   git clone [https://github.com/JoaoSantosK/nome-do-repositorio.git](https://github.com/JoaoSantosK/nome-do-repositorio.git)
   cd nome-do-repositorio
