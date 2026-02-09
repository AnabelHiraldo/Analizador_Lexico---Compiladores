%%
%class Lexer
%unicode
%public
%type String

LETRA = [a-zA-Z_]
DIGITO = [0-9]

%%
"int"|"float"|"if"|"else"|"while"
    { return "PALABRA_RESERVADA: " + yytext(); }

{LETRA}({LETRA}|{DIGITO})*
    { return "IDENTIFICADOR: " + yytext(); }

{DIGITO}+("."{DIGITO}+)?
    { return "NUMERO: " + yytext(); }

"+"|"-"|"*"|"/"|"="
    { return "OPERADOR: " + yytext(); }

";"|"("|")"|"{"|"}"
    { return "SIMBOLO: " + yytext(); }

[ \t\n\r]+
    { }

.
    { return "ERROR: " + yytext(); }
