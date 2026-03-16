package org.elis.mastrocasa.enums;

public enum ErrorType {
    
    NOT_FOUND_EXCEPTION      ("RISORSA_NON_TROVATA"),
    ALREADY_EXISTS_EXCEPTION ("CONFLITTO_DATI_DUPLICATI"),
    FORMAT_EXCEPTION         ("VALIDAZIONE_FORMATO_FALLITA"),
    DATABASE_ACCESS_EXCEPTION("ERRORE_ACCESSO_DATI"),
    UNAUTHORIZED_OPERATION   ("OPERAZIONE_NON_AUTORIZZATA");
    
    private final String msg;

    private ErrorType(String msg) {
        this.msg = msg;
    }

    public String getMsg() {
        return msg;
    }
}
