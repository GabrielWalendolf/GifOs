'''
# GIF Collection - Sistema Web com Spring Boot

Este é um sistema web simples para gerenciar uma coleção de GIFs, desenvolvido com Spring Boot, Spring Web, Spring Data JPA, Thymeleaf e H2 Database.

## Funcionalidades

- **Listar GIFs:** Visualiza todos os GIFs cadastrados em um layout de grade.
- **Cadastrar GIF:** Adiciona um novo GIF à coleção através de um formulário.
- **Editar GIF:** Modifica as informações de um GIF existente.
- **Visualizar Detalhes:** Exibe todas as informações de um único GIF.
- **Excluir GIF:** Remove um GIF da coleção.

## Tecnologias Utilizadas

- **Backend:** Java 11+, Spring Boot 3.2.0
- **Frontend:** Thymeleaf, HTML, CSS
- **Banco de Dados:** H2 (banco de dados em memória)
- **Build Tool:** Maven

## Pré-requisitos

- JDK (Java Development Kit) 11 ou superior instalado.
- Apache Maven instalado.
- Uma IDE de sua preferência (IntelliJ IDEA, Eclipse, VS Code com extensões Java).

## Como Executar o Projeto

1.  **Clone o repositório ou extraia o arquivo `.zip`** em um diretório de sua escolha.

2.  **Navegue até o diretório raiz do projeto** pelo terminal:
    ```bash
    cd gif-collection
    ```

3.  **Compile e execute o projeto usando o Maven:**
    ```bash
    mvn spring-boot:run
    ```
    O Maven irá baixar todas as dependências necessárias e iniciar a aplicação.

4.  **Acesse a aplicação** no seu navegador:
    Abra o link [http://localhost:8080/gifs](http://localhost:8080/gifs).

## Estrutura da Entidade `Gif`

A entidade principal do sistema possui os seguintes atributos:

| Atributo            | Tipo de Dado    | Descrição                                         |
| ------------------- | --------------- | --------------------------------------------------- |
| `id`                | `Long`          | Identificador único.                                |
| `titulo`            | `String`        | Título do GIF.                                      |
| `url`               | `String`        | URL direta para o arquivo do GIF.                   |
| `tags`              | `String`        | Palavras-chave separadas por vírgula.               |
| `descricaoConteudo` | `String`        | Descrição textual do conteúdo do GIF.               |
| `tamanhoArquivo`    | `String`        | Tamanho do arquivo (ex: "72KB").                    |
| `dimensoes`         | `String`        | Dimensões do GIF (ex: "320x320").                   |
| `dataCriacao`       | `LocalDateTime` | Data e hora do registro no sistema (automático).    |
| `dataUpload`        | `LocalDateTime` | Data de upload original do GIF (opcional).          |

---
*este projeto foi feito por Gabriel Walendolf & Caio Grubba.*
'''
