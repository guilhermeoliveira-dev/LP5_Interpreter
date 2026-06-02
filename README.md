# LP5_Interpreter

Este projeto visa implementar um simples interpretador de SQL, especificamente uma query de INSERT. Para tal, foi 
utilizado o padrão Interpreter, onde a query é passada como texto e seus detalhes são extraídos para o contexto. 

Cada classe que compõe a expressão contribui a sua parte do contexto, e ao fim, pode-se executar o comando usando as 
partes extraídas do texto original.

## Diagrama de Classe

![print_diagrama.png](print_diagrama.png)