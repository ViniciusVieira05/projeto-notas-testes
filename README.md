# 📘 Projeto Notas

Projeto em Java desenvolvido na disciplina **Engenharia de Software III**, do curso de Análise e Desenvolvimento de Sistemas do **IFPI – Campus Corrente**.

O objetivo é praticar **testes automatizados de unidade** com JUnit 5 e analisar a **cobertura de código** com JaCoCo.


## 🧪 Técnicas de teste aplicadas

- **Particionamento de equivalência:** um representante para cada faixa de valores
- **Análise de valor limite:** testes nas fronteiras (4,9 / 5,0 / 6,9 / 7,0 / 8,9 / 9,0)
- **Tabela de decisão:** as 8 combinações das condições de aprovação
- **Cobertura de código:** instruções e ramos medidos com JaCoCo

---

## 🛠️ Tecnologias

- Java
- Maven
- JUnit 5
- JaCoCo

---

## ▶️ Como executar

```bash
# Rodar os testes e gerar o relatório de cobertura
mvn clean verify
```

O relatório do JaCoCo fica em `target/site/jacoco/index.html`.

---

## 👤 Autor

**Seu Nome**: Vinicius Vieira Romão, ADS, IFPI – Campus Corrente
