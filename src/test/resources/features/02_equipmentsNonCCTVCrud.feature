Feature: Cadastrar equipamento
  Como usuário do aplicativo
  Quero cadastrar um equipamento
  Para poder usar os recursos disponíveis

  Scenario: Usuário cadastra o equipamento com credenciais válidas
    Given o usuário clicar em +
    When digitar o número de série "SERIAL-DO-SEU-EQUIPAMENTO-JFL" do equipamento e clicar em Avançar
    And digitar o nome do local "NOME", senha "SENHA", marcar para Salvar senha e clicar em Concluir
    Then ele deve ver na tela de equipamentos
