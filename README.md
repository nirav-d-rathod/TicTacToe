# TicTacToe


Functional Requirements (How System Behaves)
    3 * 3 Board size
    2 Player Game
    Each of them have different Piece 
    Player one starts first
    When any player forms line horizontally, vertically or diagonally it wins
    Board is been filled out, and no one is won, results in draw

    
Non-functional requirement(How well system behaves, eg. performance, security etc..)
    User do not allowed to put piece into non-empty position
    Efficiently checking result on each move


Entities (Think in chronological order)

    Player
        name
        Symbol

    Symbol (X, O)

    Board
        Symbol[3][3]

    Game Engine
