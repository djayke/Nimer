grammar T;

parse
 : block EOF
 ;

block
 : statement*
 ;

statement
 : declareStatement
 | assignmentStatement
 | ifStatement
 | whileStatement
 | forStatement
 | functionDeclaration
 | functionCallStatement
 | printStatement
 | OTHER {System.err.println("unknown char: " + $OTHER.text);}
 ;

blockStatement
 : OBRACE block CBRACE
 | statement
 ;

declareStatement
 : VAR ID SCOL
 | VAR assignmentStatement
 ;

assignmentStatement
 : assignmentExpression SCOL
 ;

assignmentExpression
 : ID ASSIGN expr
 ;

ifStatement
 : IF condition_block (ELSE IF condition_block)* (ELSE blockStatement)?
 ;

condition_block
 : expr blockStatement
 ;

returnStatement
 : RETURN expr SCOL
 ;

forStatement
    : FOR assignmentExpression SCOL expr SCOL assignmentExpression blockStatement
    ;

whileStatement
 : WHILE expr blockStatement
 ;

printStatement
 : LOG expr SCOL
 ;

functionCallStatement
 : functionCall SCOL
 ;

functionCall
 : ID OPAR arguments? CPAR
 ;

functionDeclaration
  : FUNC ID '(' parameters? ')' OBRACE block returnStatement? CBRACE
  ;

parameters
  : parameter (',' parameter)*;

parameter
  : ID;

arguments
    : expr (',' expr)*
    ;

expr
    : logicalOrExpression
    ;

logicalOrExpression
    : lval=logicalAndExpression op=OR rval=logicalOrExpression  #logicalOrExpr
    | logicalAndExpression                                      #logicalOrPass
    ;

logicalAndExpression
    : lval=logicalNotExpression op=AND rval=logicalAndExpression #logicalAndExpr
    | logicalNotExpression                                       #logicalAndPass
    ;

logicalNotExpression
    : op=NOT lval=logicalNotExpression      #logicalNotExpr
    | relationalExpression                  #logicalRelationalExpr
    ;

relationalExpression
 : lval=arithmeticExpression op=(LTEQ | GTEQ | LT | GT | EQ | NEQ) rval=arithmeticExpression #relationalExpr
 | arithmeticExpression                                                                      #arithmeticExpr
 ;

arithmeticExpression
 : op=SUB lval=arithmeticExpression                                                 #numUnaryExpr
 | <assoc=right> lval=arithmeticExpression op=POW rval=arithmeticExpression         #numPowExpr
 | lval=arithmeticExpression op=(MUL | DIV | MOD)       rval=arithmeticExpression   #numMultiplicativeExpr
 | lval=arithmeticExpression op=(ADD | SUB)             rval=arithmeticExpression   #numAdditiveExpr
 | primaryExpression                                                                #abstractExpr
 ;

primaryExpression
 : constantExpr     #constExpr
 | variableExpr     #refExpr
 | OPAR expr CPAR   #parExpr
 ;

 variableExpr
 : functionCall     #functionRefExpr
 | ID               #variableRefExpr
 ;

 constantExpr
 : (INT|FLOAT)      #constNumExpr
 | STRING           #constTextExpr
 | (TRUE|FALSE)     #constBoolExpr
 | NIL              #constNullExpr
 ;



OR : '||';
AND : '&&';
EQ : '==';
NEQ : '!=';
GT : '>';
LT : '<';
GTEQ : '>=';
LTEQ : '<=';
ADD : '+';
SUB : '-';
MUL : '*';
DIV : '/';
MOD : '%';
POW : '^';
NOT : '!';

SCOL : ';';
ASSIGN : '=';
OPAR : '(';
CPAR : ')';
OBRACE : '{';
CBRACE : '}';

TRUE : 'true';
FALSE : 'false';
NIL : 'nil';
IF : 'if';
ELSE : 'else';
WHILE : 'while';
FOR : 'for';
FUNC : 'func';
RETURN : 'return';
LOG : 'log';
VAR : 'var';

ID
 : [a-zA-Z_] [a-zA-Z_0-9]*
 ;

INT
 : [0-9]+
 ;

FLOAT
 : [0-9]+ '.' [0-9]*
 | '.' [0-9]+
 ;

STRING
 : '"' (~["\r\n] | '""')* '"'
 ;

COMMENT
 : '#' ~[\r\n]* -> skip
 ;

SPACE
 : [ \t\r\n] -> skip
 ;

OTHER
 : .
 ;
