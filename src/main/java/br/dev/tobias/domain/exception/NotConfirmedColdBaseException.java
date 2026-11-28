package br.dev.tobias.domain.exception;

public class NotConfirmedColdBaseException extends RuntimeException {
    public NotConfirmedColdBaseException() {
        super("Essa operação poderá demorar, pois será necessário consultar dados de base histórica. Deseja prosseguir?");
    }
}
