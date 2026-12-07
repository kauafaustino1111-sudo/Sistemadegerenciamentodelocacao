package locadora.controller;
//Uma exceção personalizada simples para avisar a tela quando alguma regra for quebrada
//(ex: equipamento já alugado, cliente não encontrado, código repetido).

  public class LocadoraException extends Exception {
      public LocadoraException(String mensagem) {
          super(mensagem);
      }
  }