package Exercicio4;

public interface IValidador {

    void setProximo(IValidador proximoValidador);

    boolean validar(ContextoValidacao contexto);
}