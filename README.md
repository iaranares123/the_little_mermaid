<div align="center">

# 🧜‍♀️ Projeto A Pequena Sereia 


<h3>
  Uma simulação orientada a objetos do reino de Atlântida e além,<br>
  explorando magia, taxonomia marinha e padrões de projeto avançados.
</h3>

</div>

---

## 🌊 Introdução

Este projeto modela o universo de **"A Pequena Sereia"** utilizando conceitos robustos de Programação Orientada a Objetos (POO). O sistema simula a interação entre reinos (Marinho e Terrestre), a biologia de seres diversos (Humanos, Sereias, Crustáceos) e um complexo sistema de magia.

O foco principal é a aplicação prática de Padrões de Projeto (Design Patterns) para resolver problemas de arquitetura, como o gerenciamento de personagens únicos e a flexibilidade de poderes mágicos.

---

## 🏗 Estrutura do projeto

O código (`com.pequena_sereia`) está estruturado para refletir a taxonomia e as funcionalidades do mundo:

| Categoria | Ícone | Classes Principais |
| :--- | :---: | :--- |
| **Seres Vivos** | 🧬 | `Ser` (Base), `Aquatico`, `SerTerrestre`. |
| **Fauna Marinha** | 🦀 | `Comuns` (Animais), `Crustaceo`, `Peixe`, `Cetaceos`, `Equinodermos`, `Invertebrados`, `Tartaruga`. |
| **Seres Mágicos** | 🔱 | `ItemMagico` (Seres sencientes com magia): `Sereia`, `Tritao`, `Polvo` (Ursula), `EnguiaDemoniaca`. |
| **Fauna Terrestre**| 🦅 | `Mamifero` (Base), `Humano` (Eric), `NaoHumano`, `Aves`. |
| **Magia & Poder** | ✨ | `Poder` (Bridge), `ExplosaoMagica`, `CantoHipnotizante`, `ContratoMagico`. |
| **Itens & Sistemas**| 🧭 | `Objeto`, `ItemHumano`, `Magico`, `Sistema` (Navegacao, Musica). |

---

## 🧩 Design Patterns

A arquitetura do projeto implementa padrões clássicos para garantir extensibilidade:

### 1. Objeto unico
Utilizado para garantir que personagens únicos na história tenham apenas uma instância no sistema.

* **Onde:** `Sebastiao.java`, `Linguado.java`
* **Contexto:** Só existe um Sebastião e um melhor amigo Linguado.
* **Código:**
    ```java
    public static Sebastiao getInstancia() {
        if (instancia == null) { instancia = new Sebastiao(); }
        return instancia;
    }
    ```

### 2. Ponte
Fundamental para o sistema de magia. Separa a **abstração** do poder (se ele é ofensivo ou suporte) da sua **implementação** (que tipo de magia é executada).

* **Onde:** `Poder.java` (Abstração) ↔ `PoderImplementacao.java` (Interface).
* **Implementações:** `ExplosaoMagica`, `CantoHipnotizante`.
* **Refinamentos:** `Ofensivo`, `Suporte`.
* **Benefício:** Permite criar um `Tritao` com `Suporte` usando `ExplosaoMagica`, ou uma `Sereia` com `Ofensivo` usando `CantoHipnotizante`, sem multiplicar classes.

---

## ⚔️ Main

A classe `Main.java` orquestra o cenário, instanciando os reinos e personagens:

1.  **Criação de Reinos:** Instancia `Marinho` (Atlântica) e `Terrestre`.
2.  **Personagens Ponte:** Cria `Ariel` (Sereia) equipada com `Ofensivo` + `CantoHipnotizante`.
3.  **Personagens Objeto Unico:** Invoca `Sebastiao.getInstancia()` e o faz "falar".
4.  **Vilões:** Cria `Ursula` (Polvo) com magias de alto nível e contratos mágicos.
5.  **Interação:** Demonstra o uso de poderes (`s.getPoder().usar()`) e exibição de detalhes via `toString()`.

-----

## 🚀 Uso

Para executar a simulação de Atlântica:

1.  **Clone o repositório**


2.  **Compile os arquivos**

3.  **Execute o Main**

-----

## 🛠 Tecnologias Utilizadas

  * **Conceitos:** Herança, Polimorfismo, Encapsulamento, Interfaces, Enums.
  * **Padrões:** Objeto unico, Ponte.

-----
