<?php

$input = $_POST['input'];

file_put_contents(
"C:\\xampp\\htdocs\\compilerDesign\\compiler\\input.txt",
strtolower($input)
);

shell_exec(
"C:\\xampp\\htdocs\\compilerDesign\\compiler\\scanner.exe < C:\\xampp\\htdocs\\compilerDesign\\compiler\\input.txt"
);

$output = shell_exec(
"java -cp C:\\xampp\\htdocs\\compilerDesign\\compiler Main"
);

echo $output;

?>