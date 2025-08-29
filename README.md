# Sistema de Gestão de Funcionários

Este projeto Java implementa um sistema completo para gestão de funcionários de uma indústria, atendendo aos requisitos especificados no teste técnico.

## Funcionalidades

1. **Cadastro de Pessoas e Funcionários**
   - Classe Pessoa com nome e data de nascimento
   - Classe Funcionário que estende Pessoa com salário e função

2. **Operações de Gestão**
   - Inserção de funcionários a partir de uma tabela
   - Remoção de funcionários específicos
   - Aplicação de aumentos salariais
   - Agrupamento por função
   - Filtros por data de aniversário
   - Cálculo de idade e salários mínimos

3. **Relatórios**
   - Listagem completa de funcionários
   - Funcionários agrupados por função
   - Aniversariantes por mês
   - Funcionário mais velho
   - Lista ordenada alfabeticamente
   - Total de salários
   - Conversão para salários mínimos

## Estrutura do Projeto

gestao-funcionarios/
├── src/ # Código fonte Java
├── bin/ # Arquivos compilados (gerado automaticamente)
├── data/ # Dados dos funcionários
├── .vscode/ # Configurações do VS Code
└── README.md # Este arquivo
text


## Classes Implementadas

### Pessoa.java
Classe base com atributos:
- `nome`: String
- `dataNascimento`: LocalDate

### Funcionario.java
Estende Pessoa com atributos:
- `salario`: BigDecimal
- `funcao`: String

### Principal.java
Classe principal que executa todas as operações requisitadas.

## Como Executar

### Pré-requisitos
- Java JDK 11 ou superior
- VS Code com extensão Java Pack

### Passos para execução
1. Clone ou baixe o projeto
2. Abra a pasta no VS Code
3. Compile o projeto (Ctrl+Shift+B)
4. Execute a classe Principal

### Execução via terminal
```bash
cd gestao-funcionarios
javac -d bin src/*.java
java -cp bin Principal

Requisitos Atendidos

✅ 3.1 - Inserir todos os funcionários da tabela
✅ 3.2 - Remover o funcionário "João"
✅ 3.3 - Imprimir funcionários com formatação adequada
✅ 3.4 - Aplicar aumento de 10% nos salários
✅ 3.5 - Agrupar funcionários por função em Map
✅ 3.6 - Imprimir funcionários agrupados por função
✅ 3.8 - Imprimir aniversariantes dos meses 10 e 12
✅ 3.9 - Imprimir funcionário com maior idade
✅ 3.10 - Imprimir funcionários em ordem alfabética
✅ 3.11 - Imprimir total dos salários
✅ 3.12 - Imprimir salários em múltiplos do mínimo
Formatações Implementadas

    Datas: formato dd/MM/yyyy (ex: 18/10/2000)

    Valores monetários: separador de milhar como ponto e decimal como vírgula (ex: 2.009,44)

    Salários mínimos: cálculo baseado em R$ 1.212,00

Exemplo de Saída
text

=== LISTA DE FUNCIONÁRIOS ===
Nome      Nascimento     Salário        Função        
------------------------------------------------
Maria     18/10/2000     2.009,44      Operador      
Caio      02/05/1961     9.836,14      Coordenador   
Miguel    14/10/1988     19.119,88     Diretor       
Alice     05/01/1995     2.234,68      Recepcionista 
Heitor    19/11/1999     1.582,72      Operador      
Arthur    31/03/1993     4.071,84      Contador      
Laura     08/07/1994     3.017,45      Gerente       
Heloísa   24/05/2003     1.606,85      Eletricista   
Helena    02/09/1996     2.799,93      Gerente       

Tecnologias Utilizadas

    Java SE 11+

    Classes do pacote java.time para manipulação de datas

    BigDecimal para cálculos monetários precisos

    Collections Framework para manipulação de listas e maps

    Stream API para processamento de dados

Observações

O projeto foi desenvolvido seguindo boas práticas de programação Java, com:

    Código bem estruturado e comentado

    Tratamento adequado de exceções

    Uso de tipos apropriados para cada dado

    Formatação consistente de saída

    Separação de responsabilidades entre classes

Autor

Desenvolvido como parte de teste técnico para vaga de desenvolvedor Java.
text


## Como Executar o Projeto

1. Crie a estrutura de pastas conforme mostrado acima
2. Adicione os arquivos em suas respectivas pastas
3. Abra o projeto no VS Code
4. Instale a extensão "Extension Pack for Java" se necessário
5. Compile e execute o projeto

### Comandos úteis no terminal:

```bash
# Compilar
javac -d bin src/*.java

# Executar
java -cp bin Principal

# Compilar e executar com um comando
javac -d bin src/*.java && java -cp bin Principal