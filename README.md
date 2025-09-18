# Sistema de Gestão de Pedidos em Java (POO)

Este projeto é um exercício de **Programação Orientada a Objetos (POO) em Java**, que simula um sistema de gerenciamento de pedidos. Nele, é possível cadastrar clientes, criar pedidos e adicionar itens aos pedidos, organizando todas as informações de forma estruturada.

## Funcionalidades

- Cadastro de clientes com nome, e-mail e data de nascimento.
- Criação de pedidos associados a clientes, com status definido por um **enum** (`PENDING_PAYMENT`, `PROCESSING`, `SHIPPED`, etc.).
- Inclusão de múltiplos itens em cada pedido, com nome do produto, preço e quantidade.
- Cálculo automático do total do pedido (somatório dos itens).
- Impressão detalhada do pedido, mostrando informações do cliente, itens e valor total.

## Tecnologias Utilizadas

- Java SE
- Conceitos de **POO**: classes, objetos, encapsulamento, composição e enum.
- Entrada de dados via `Scanner` e formatação de datas com `SimpleDateFormat`.

## Estrutura do Projeto

- `entities/` → Contém as classes principais: `Client`, `Order`, `OrderItem`, `Product`.
- `entities/enums/` → Contém o enum `OrderStatus`.
- `application/Program.java` → Classe principal que executa o sistema.
