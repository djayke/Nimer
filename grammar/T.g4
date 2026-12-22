
grammar T;

parse
    : statement* EOF
    ;

block
    : OBRACE statement* CBRACE
    ;

// --------------------------------------------------
// Statements
// --------------------------------------------------

statement
    : declareStatement
    | assignmentStatement
    | ifStatement
    | whileStatement
    | forStatement
    | functionDeclaration
    | returnStatement
    | printStatement
    | expressionStatement
    ;

expressionStatement
    : expr SCOL
    ;

declareStatement
    : VAR ID (ASSIGN expr)? SCOL
    ;

assignmentStatement
    : ID ASSIGN expr SCOL
    ;

ifStatement
    : IF conditionBlock
      (ELSE IF conditionBlock)*
      (ELSE block)?
    ;

conditionBlock
    : expr block
    ;

whileStatement
    : WHILE expr block
    ;

forStatement
    : FOR declareStatement
      expr SCOL //expressionStatement
      assignmentStatement
      block
    ;

functionDeclaration
    : FUNC ID OPAR parameters? CPAR block
    ;

returnStatement
    : RETURN expr SCOL
    ;

printStatement
    : LOG expr SCOL
    ;

// --------------------------------------------------
// Function arguments
// --------------------------------------------------

parameters
    : parameter (COMMA parameter)*
    ;

parameter
    : ID
    ;

arguments
    : expr (COMMA expr)*
    ;

// --------------------------------------------------
// Expressions
// --------------------------------------------------

expr
    : logicalOrExpression
    ;

logicalOrExpression
    : logicalAndExpression (OR logicalAndExpression)*
    ;

logicalAndExpression
    : logicalNotExpression (AND logicalNotExpression)*
    ;

logicalNotExpression
    : NOT logicalNotExpression
    | relationalExpression
    ;

relationalExpression
    : additiveExpression
      ((LTEQ | GTEQ | LT | GT | EQ | NEQ) additiveExpression)?
    ;

additiveExpression
    : multiplicativeExpression ((ADD | SUB) multiplicativeExpression)*
    ;

multiplicativeExpression
    : unaryExpression ((MUL | DIV | MOD) unaryExpression)*
    ;

unaryExpression
    : SUB unaryExpression
    | powerExpression
    ;

powerExpression
    : primaryExpression (POW unaryExpression)?
    ;

primaryExpression
    : functionCall
    | constantExpr
    | ID
    | OPAR expr CPAR
    ;

functionCall
    : ID OPAR arguments? CPAR
    ;

constantExpr
    : INT
    | FLOAT
    | STRING
    | TRUE
    | FALSE
    | NIL
    ;

// --------------------------------------------------
// Lexer
// --------------------------------------------------

OR      : '||';
AND     : '&&';

EQ      : '==';
NEQ     : '!=';
GT      : '>';
LT      : '<';
GTEQ    : '>=';
LTEQ    : '<=';

ADD     : '+';
SUB     : '-';
MUL     : '*';
DIV     : '/';
MOD     : '%';
POW     : '^';
NOT     : '!';

SCOL    : ';';
COMMA   : ',';
ASSIGN  : '=';

OPAR    : '(';
CPAR    : ')';
OBRACE  : '{';
CBRACE  : '}';

TRUE    : 'true';
FALSE   : 'false';
NIL     : 'nil';

IF      : 'if';
ELSE    : 'else';
WHILE   : 'while';
FOR     : 'for';

FUNC    : 'func';
RETURN  : 'return';
LOG     : 'log';
VAR     : 'var';

ID
    : [a-zA-Z_] [a-zA-Z_0-9]*
    ;

FLOAT
    : [0-9]+ '.' [0-9]*
    | '.' [0-9]+
    ;

INT
    : [0-9]+
    ;

STRING
    : '"' (~["\r\n] | '""')* '"'
    ;

COMMENT
    : '#' ~[\r\n]* -> skip
    ;

SPACE
    : [ \t\r\n]+ -> skip
    ;
