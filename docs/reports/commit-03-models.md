# Relatório de Desenvolvimento — GesKitInfo

## Commit 3 — Implementação dos modelos fundamentais Android

**Área:** Aplicação Android  
**Linguagem:** Java  
**Package:** `ao.co.isptec.aplm.geskitinfo.models`

### 1. Objectivo

Criar os modelos fundamentais que representam as principais entidades do GesKitInfo, estabelecendo uma estrutura inicial para gerir utilizadores, equipamentos, pedidos de empréstimo, estados e localizações.

### 2. Trabalho realizado

Foram implementadas cinco classes/enums:

**2.1. User.java**

Representa um utilizador do sistema.

Atributos:
- `email`: endereço de correio electrónico institucional.
- `area`: área ou departamento do utilizador.

Foram implementados construtor vazio, construtor parametrizado, getters e setters.

**2.2. Equipment.java**

Representa um equipamento informático.

Atributo:
- `code`: código de identificação do equipamento.

O código foi definido como `String`, permitindo representar identificadores numéricos ou códigos associados a QR Code.

**2.3. LoanStatus.java**

Enumeração responsável por representar os estados possíveis de um pedido:

- `PENDENTE`
- `DEVOLVIDO`
- `REPASSADO`
- `ARQUIVADO`

**2.4. LoanRequest.java**

Representa um pedido de empréstimo de equipamentos.

Atributos:
- `code`: código de identificação do pedido.
- `requestDate`: data de criação do pedido.
- `requester`: utilizador solicitante.
- `technician`: técnico responsável.
- `equipments`: lista de equipamentos associados.
- `status`: estado actual do pedido.

Foram implementados os construtores, getters e setters.

**2.5. Location.java**

Representa uma localização física da instituição.

Atributos:
- `name`: nome da localização.
- `latitude`: coordenada de latitude.
- `longitude`: coordenada de longitude.
- `radius`: raio da área de localização.
- `wifiIds`: identificadores das redes Wi-Fi associadas.

Os atributos GPS foram definidos com o tipo `Double`, permitindo representar valores nulos quando não existirem coordenadas disponíveis.

### 3. Organização do código

Os modelos foram agrupados no package:

`ao.co.isptec.aplm.geskitinfo.models`

Esta organização separa as estruturas de dados da lógica de apresentação, comunicação e restantes responsabilidades da aplicação.

### 4. Resultado

Foi criada a estrutura inicial de modelos de domínio Android, que servirá de base para a implementação das funcionalidades de gestão de utilizadores, equipamentos, pedidos de empréstimo e localização.

### 5. Próximas etapas

- Validar a compilação do projecto.
- Preparar a comunicação com o servidor Spring Boot.
- Implementar os mecanismos de autenticação.
- Desenvolver os ecrãs e funcionalidades da aplicação.

### 6. Identificação do commit

**Mensagem proposta:**

`feat(android): add core application models`

**Estado:** Aguardando validação final da compilação e commit no GitHub.