# 📊 Projeto ApdexTest

Este repositório foi criado por **Rafael Romanini – RM 554637** como parte de estudos práticos de métricas de **desempenho de sistemas**.  
O foco é explorar o **ApDex (Application Performance Index)**, um índice simples e eficaz para avaliar a percepção de usuários quanto à performance de aplicações.

---

## 🔎 O que é ApDex?

O **Application Performance Index (ApDex)** é um padrão internacional que converte **tempos de resposta** em um valor **de 0 a 1**, refletindo o grau de satisfação dos usuários:

- **1.0** → Todos satisfeitos  
- **0.5** → Metade satisfeitos  
- **0.0** → Ninguém satisfeito  

Essa métrica é amplamente utilizada em monitoramento de aplicações e acordos de nível de serviço (SLA).

---

## ⚙️ Como funciona o cálculo

O ApDex se baseia em um **limiar T** (tempo máximo considerado ideal).  
As respostas são classificadas em três grupos:

- **Satisfeito (S):** resposta ≤ T  
- **Tolerante (T):** resposta > T e ≤ 4T  
- **Frustrado (F):** resposta > 4T  

**Fórmula:**

ApDex = (S + (T / 2)) / Total de Respostas

---

## 🧮 Exemplo prático

Se **T = 2s** e temos três medições:

- 1.5s → Satisfeito  
- 2.8s → Tolerante  
- 8s   → Frustrado  

Cálculo:

S = 1
T = 1
F = 1
Total = 3

ApDex = (1 + (1/2)) / 3
ApDex = 1.5 / 3
ApDex = 0.5

➡️ **Resultado: 0.5** → experiência considerada *ruim/tolerável*.  

---

## 📈 Interpretação dos valores

| Intervalo  | Classificação |
|------------|---------------|
| 0.94 – 1.00 | Excelente |
| 0.85 – 0.93 | Bom |
| 0.70 – 0.84 | Razoável |
| 0.50 – 0.69 | Ruim |
| 0.00 – 0.49 | Inaceitável |

---

## ✅ Vantagens do ApDex

- Traz **padrão único** para medir satisfação do usuário.  
- Facilita comparações entre diferentes aplicações.  
- Ajuda a encontrar gargalos de desempenho.  
- É um indicador objetivo para contratos de **SLA**.  

---

## 🚀 Conclusão

O ApDex é uma métrica **simples, padronizada e poderosa** para avaliar a experiência real do usuário.  
Com ele, é possível tomar decisões embasadas sobre **otimização de performance**, priorizar melhorias e aumentar a confiabilidade de sistemas e serviços.  

---

## 📂 Como clonar este projeto

```bash
# Clone o repositório
git clone https://github.com/rafaelromanini/ApdexTest.git

# Acesse a pasta
cd ApdexTest
