package Runtime.Operator;

public enum Operator {
    // Arithmetic
    ADD,
    SUB,
    MUL,
    DIV,
    MOD,
    POW,

    // Relational
    LESS_THAN,
    GREATER_THAN,
    LESS_THAN_OR_EQUAL,
    GREATER_THAN_OR_EQUAL,
    EQUAL,
    NOT_EQUAL,

    // Logical
    AND,
    OR,
    NOT,

    // Access
    NEW,
    MEMBER_ACCESS,
    MEMBER_REFERENCE,
    MEMBER_ASSIGNMENT
}