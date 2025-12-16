public enum Piece {
    EMPTY("-"),
    X("X"),
    O("O");

    private final String symbol;

    Piece(String symbol){
        this.symbol = symbol;
    }

    @Override
    public String toString(){
        return this.symbol; 
    }
}