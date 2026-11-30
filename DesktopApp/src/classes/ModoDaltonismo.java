package classes;

/** Adaptações de cores; não são filtros de simulação visual. */
public enum ModoDaltonismo {
    PADRAO("Padrão"), DALTONISMO("Daltonismo");

    private final String nome;
    ModoDaltonismo(String nome) { this.nome = nome; }
    @Override public String toString() { return nome; }
}
