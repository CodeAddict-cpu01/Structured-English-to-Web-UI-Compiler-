public class Lexer {
    public String[] tokenize(String input) {
        input = input.toLowerCase();
        return input.split(" ");
    }
}