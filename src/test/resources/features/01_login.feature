Feature: Login no aplicativo
  Como usuário do aplicativo
  Quero acessar minha conta
  Para poder usar os recursos disponíveis

  Scenario: Usuário faz login com credenciais inválidas
    Given que o aplicativo está aberto
    When o usuario digitar email e senha invalidos
    And clicar no botão Entrar
    Then deve ver a mensagem de Usuário não encontrado.

  Scenario: Usuário faz login com credenciais válidas
    Given que o aplicativo está aberto
    When o usuario digitar o usuário "SEU-EMAIL-REAL" e senha "SUA-SENHA-REAL"
    And clicar no botão Entrar
    Then clicar no botão para habilitar biometria depois

