public enum Genero {
    ACAO,
    COMEDIA,
    FICCAO,
    SUSPENSE;

    @Override
    public String toString() {
        return switch (this) {
            case ACAO -> "Ação";
            case COMEDIA -> "Comédia";
            case FICCAO -> "Drama";
            case SUSPENSE -> "Suspense";
        };
    }
}
