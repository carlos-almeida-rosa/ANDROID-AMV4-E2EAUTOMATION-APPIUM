# 📱 Mobile Automation Project - Appium & Cucumber

Este projeto é um framework de automação de testes para dispositivos Android, desenvolvido para validar as funcionalidades do aplicativo **ACTIVE MOBILE V4**. A arquitetura foi pensada para ser escalável, de fácil manutenção e segue os padrões de mercado para engenharia de QA.

---

## 🛠️ Tecnologias e Ferramentas

O projeto utiliza o que há de mais moderno no ecossistema de automação Java:

* **Java 21**: Versão LTS mais recente, garantindo performance e recursos de linguagem modernos.
* **Appium (Java Client 10.0.0)**: Driver para automação mobile que permite interagir com elementos nativos do Android.
* **Selenium 4.39.0**: Utilizado como base para comandos de busca e interações de rede.
* **Cucumber 7.x**: Framework para suporte ao BDD (Behavior Driven Development), permitindo escrita de testes em Gherkin.
* **JUnit 5**: Motor de execução dos testes.
* **Maven**: Gerenciador de dependências e build do projeto.
* **Java Faker**: Biblioteca para geração de massa de dados aleatória e realista (nomes, telefones, etc.).

---

## 🏗️ Padrões de Projeto e Arquitetura

O framework foi construído utilizando o **Page Object Model (POM)**, que divide o projeto em camadas de responsabilidade:

1.  **Features (`src/test/resources/features`)**: Arquivos `.feature` escritos em Gherkin, definindo o comportamento esperado do usuário.
2.  **Steps (`src/test/java/steps`)**: Camada de "cola" que traduz os passos do Gherkin para chamadas de métodos Java.
3.  **Pages (`src/test/java/pages`)**: Contém a lógica de interação com a UI. Cada tela do app possui sua própria classe, encapsulando os seletores (`By`) e métodos de ação.
4.  **Support (`src/test/java/support`)**: Classes utilitárias:
    * `Utils`: Configuração do Driver (Capabilities), esperas explícitas (`WebDriverWait`) e lógica de Scroll nativo.
    * `DataGenerator`: Centralização da geração de dados dinâmicos com Faker.

---

## 🚀 Diferenciais Técnicos

* **Scroll Inteligente**: Implementação de `UiScrollable` via `UiAutomator2`, permitindo que o teste realize scroll automático na tela até encontrar o elemento desejado.
* **Esperas Dinâmicas**: Uso de `Explicit Waits` em vez de pausas fixas (`Thread.sleep`), tornando a execução mais rápida e menos propensa a falhas por latência.
* **Massa de Dados Dinâmica**: Redução da dependência de dados fixos, utilizando o Faker para simular diferentes usuários a cada execução.
* **Configuração de Capabilities**: Uso de `UiAutomator2Options` para gerenciamento robusto da sessão, com comandos para pular animações e gerenciar permissões automaticamente.

---

## 📋 Como Executar o Projeto

### Pré-requisitos
* **Appium Server** instalado e rodando (porta padrão `4723`).
* **Android SDK** configurado.
* Um dispositivo real ou emulador com a **Depuração USB** ativa.

### Execução
1.  Clone este repositório.
2.  No arquivo `support/Utils.java`, ajuste o `UDID` para o identificador do seu aparelho (obtenha via `adb devices`).
3.  Na 01_login_feature.feature insira um email e uma senha real.
4.  Na 02_equipmentsNonCCTVCrud.feature insira um serial e senha de um equipamento real. O equipamento utilizado para teste foi QC 1001. O Nome do local fica a escolha do usuário.
5.  Execute via IDE através do arquivo `runners/TestRunner.java` ou via terminal Maven:
    ```bash
    mvn clean test
    ```

---

## 📊 Relatórios
Após a execução, o Cucumber gera um relatório HTML detalhado na pasta:
`target/cucumber-report.html`

---

## ⚠️ Disclaimer / Aviso Legal
Este projeto é independente e foi desenvolvido para fins de estudo de automação de testes. 
O aplicativo Active Mobile V4 é de propriedade intelectual da JFL Alarmes. 
Nenhum código-fonte do aplicativo foi utilizado ou violado, 
apenas a interface pública foi mapeada para fins de exercício técnico.

---

**Desenvolvido por [Carlos Rosa]**