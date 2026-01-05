Feature: Ativar e Desativar PGM do equipamento
  Como usuário do aplicativo
  Quero ativar e desativar a PGM do equipamento
  Para acionar coisas

  Scenario: Usuário ativa e desativa a PGM do equipamento
    Given que o aplicativo está aberto conectado no equipamento
    When o usuario cria outro usuario na quinta posicao
    Then o usuario deleta outro usuario na quinta posicao e retorna para a tela home
