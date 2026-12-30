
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
    : variableDeclaration
    | functionDeclaration
    | classDeclaration
    | assignmentStatement
    | ifStatement
    | whileStatement
    | forStatement
    | returnStatement
    | breakStatement
    | continueStatement
    | printStatement
    | scanStatement
    | expressionStatement
    ;

expressionStatement
    : expr SCOL
    ;

variableDeclaration
    : VAR ID (ASSIGN expr)? SCOL
    ;

assignmentStatement
    : ID ASSIGN expr SCOL # VariableAssignment
    | primaryExpression DOT ID ASSIGN expr SCOL # PropertyAssignment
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
    : FOR variableDeclaration
      expr SCOL //expressionStatement
      assignmentStatement
      block
    ;

functionDeclaration
    : FUNC ID OPAR parameters? CPAR block
    ;

returnStatement
    : RETURN expr? SCOL
    ;

printStatement
    : PRINT expr SCOL
    ;

scanStatement
    : SCAN OPAR ID CPAR SCOL
    ;

breakStatement
    : BREAK SCOL
    ;

continueStatement
    : CONTINUE SCOL
    ;

// --------------------------------------------------
// Class
// --------------------------------------------------
classDeclaration
    : CLASS ID (EXTENDS ID)? '{' classMember* '}'
    ;

classMember
    : variableDeclaration
    | functionDeclaration
    | constructorDeclaration
    ;

constructorDeclaration
    : ID '(' parameters? ')' block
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
    : logicalOrExpression op=OR logicalAndExpression # LogicalOrBinary
    | logicalAndExpression                           # LogicalOrBase
    ;

logicalAndExpression
    : logicalAndExpression op=AND logicalNotExpression  # LogicalAndBinary
    | logicalNotExpression                              # LogicalAndBase
    ;

logicalNotExpression
    : NOT logicalNotExpression
    | relationalExpression
    ;

relationalExpression
    : relationalExpression op=(LT| GT | LTEQ | GTEQ | EQ | NEQ) additiveExpression        # RelationalBinary
    | additiveExpression                                                                  # RelationalBase
    ;

additiveExpression
    : additiveExpression op=(ADD | SUB) multiplicativeExpression    # AdditiveBinary
    | multiplicativeExpression                                      # AdditiveBase
    ;

multiplicativeExpression
    : multiplicativeExpression op=(MUL | DIV | MOD) unaryExpression # MultiplicativeBinary
    | unaryExpression                                               # MultiplicativeBase
    ;

unaryExpression
    : SUB unaryExpression
    | powerExpression
    ;

powerExpression
    : primaryExpression (POW unaryExpression)?
    ;

primaryExpression
    : functionCall                                      # PrimaryFunctionCall
    | newExpression                                     # PrimaryNew
    | constantExpr                                      # PrimaryConstant
    | primaryExpression DOT ID OPAR arguments? CPAR     # PrimaryMethodCall
    | primaryExpression DOT ID                          # PrimaryProperty
    | ID                                                # PrimaryVariable
    | OPAR expr CPAR                                    # PrimaryParenthesized
    ;

newExpression
    : NEW ID OPAR arguments? CPAR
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
DOT     : '.';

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
BREAK   : 'break';
CONTINUE: 'continue';
PRINT   : 'print';
SCAN    : 'scan';
VAR     : 'var';
CLASS   : 'class';
NEW     : 'new';
EXTENDS : 'extends';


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
