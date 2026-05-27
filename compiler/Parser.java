public class Parser {

    public String parse(String[] tokens) {

        if(tokens[0].equals("create") && tokens[tokens.length-1].equals("box")) {
            return "CREATE_BOX";
        }

        if(tokens[0].equals("change") && tokens[1].equals("background")) {
            return "CHANGE_BG";
        }

        return "INVALID";
    }
}