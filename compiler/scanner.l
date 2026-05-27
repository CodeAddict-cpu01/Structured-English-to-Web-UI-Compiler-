%{
#include <stdio.h>

FILE *yyout;
%}

%%

create { fprintf(yyout, "CREATE "); }

remove { fprintf(yyout, "REMOVE "); }

box { fprintf(yyout, "BOX "); }

circle { fprintf(yyout, "CIRCLE "); }

triangle { fprintf(yyout, "TRIANGLE "); }

button { fprintf(yyout, "BUTTON "); }

heading { fprintf(yyout, "HEADING "); }

paragraph { fprintf(yyout, "PARAGRAPH "); }

rounded { fprintf(yyout, "ROUNDED "); }

background { fprintf(yyout, "BACKGROUND "); }

red|blue|green|pink|yellow|purple|black|orange { fprintf(yyout, "COLOR(%s) ", yytext); }

[a-zA-Z]+ { fprintf(yyout, "TEXT(%s) ", yytext); }

[0-9]+ { fprintf(yyout, "NUMBER(%s) ", yytext); }

"+" { fprintf(yyout, "PLUS "); }

"-" { fprintf(yyout, "MINUS "); }

"*" { fprintf(yyout, "MULTIPLY "); }

"/" { fprintf(yyout, "DIVIDE "); }

[ \t\n]+ ;

. { fprintf(yyout, "UNKNOWN "); }

%%

int yywrap() {
    return 1;
}

int main() {

    yyout = fopen("tokens.txt", "w");

    yylex();

    fclose(yyout);

    return 0;
}