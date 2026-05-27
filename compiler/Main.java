import java.io.*;

public class Main {

    public static void main(String[] args) throws Exception {

        BufferedReader br =
            new BufferedReader(new FileReader("tokens.txt"));

        String tokens = br.readLine();

        br.close();

        if(tokens == null) {

            System.out.println("<div>No tokens found</div>");
            return;
        }

        String color = "gray";

        if(tokens.contains("COLOR(")) {

            int start = tokens.indexOf("COLOR(") + 6;
            int end = tokens.indexOf(")");

            color = tokens.substring(start, end);
        }

        // CREATE BOX

        if(tokens.contains("CREATE") &&
           tokens.contains("BOX")) {

            String style =
                "width:120px;height:120px;" +
                "background-color:" + color + ";" +
                "margin:10px;" +
                "display:inline-block;";

            if(tokens.contains("ROUNDED")) {

                style += "border-radius:20px;";
            }

            System.out.println(

                "<div class='box' style='" +
                style +
                "'></div>"
            );
        }

        // CREATE CIRCLE

        else if(tokens.contains("CREATE") &&
                tokens.contains("CIRCLE")) {

            System.out.println(

                "<div class='circle' style='width:120px;" +
                "height:120px;" +
                "background-color:" + color + ";" +
                "border-radius:50%;" +
                "margin:10px;" +
                "display:inline-block;'></div>"
            );
        }

        // CREATE TRIANGLE

        else if(tokens.contains("CREATE") &&
                tokens.contains("TRIANGLE")) {

            System.out.println(

                "<div class='triangle' style='width:0;" +
                "height:0;" +
                "border-left:60px solid transparent;" +
                "border-right:60px solid transparent;" +
                "border-bottom:120px solid " + color + ";" +
                "margin:10px;" +
                "display:inline-block;'></div>"
            );
        }

        // CREATE BUTTON

        else if(tokens.contains("CREATE") &&
                tokens.contains("BUTTON")) {

            System.out.println(

                "<button class='generatedBtn' " +

                "style='padding:10px 20px;" +
                "margin:10px;" +
                "border:none;" +
                "border-radius:10px;" +
                "background:#00adb5;" +
                "color:white;" +
                "font-size:16px;'>" +

                "Button</button>"
            );
        }

        // CREATE HEADING

        else if(tokens.contains("CREATE") &&
                tokens.contains("HEADING")) {

            String text = extractText(tokens);

            System.out.println(

                "<h1 style='margin:10px;'>" +
                text +
                "</h1>"
            );
        }

        // CREATE PARAGRAPH

        else if(tokens.contains("CREATE") &&
                tokens.contains("PARAGRAPH")) {

            String text = extractText(tokens);

            System.out.println(

                "<p style='margin:10px;" +
                "font-size:18px;'>" +
                text +
                "</p>"
            );
        }

        // CHANGE BACKGROUND

        else if(tokens.contains("BACKGROUND")) {

            System.out.println(

                "<script>" +
                "document.body.style.background='" +
                color +
                "';" +
                "</script>"
            );
        }

        // REMOVE BOX

        else if(tokens.contains("REMOVE") &&
                tokens.contains("BOX")) {

            System.out.println(

                "<script>" +

                "let b=document.querySelector('.box');" +

                "if(b) b.remove();" +

                "</script>"
            );
        }

        // REMOVE CIRCLE

        else if(tokens.contains("REMOVE") &&
                tokens.contains("CIRCLE")) {

            System.out.println(

                "<script>" +

                "let c=document.querySelector('.circle');" +

                "if(c) c.remove();" +

                "</script>"
            );
        }

        // REMOVE TRIANGLE

        else if(tokens.contains("REMOVE") &&
                tokens.contains("TRIANGLE")) {

            System.out.println(

                "<script>" +

                "let t=document.querySelector('.triangle');" +

                "if(t) t.remove();" +

                "</script>"
            );
        }

        // REMOVE BUTTON

        else if(tokens.contains("REMOVE") &&
                tokens.contains("BUTTON")) {

            System.out.println(

                "<script>" +

                "let btn=document.querySelector('.generatedBtn');" +

                "if(btn) btn.remove();" +

                "</script>"
            );
        }

        // CALCULATIONS

        else if(tokens.contains("NUMBER")) {

            String expr = tokens;

            int result = 0;

            try {

                int first = extractFirstNumber(expr);
                int second = extractSecondNumber(expr);

                if(expr.contains("PLUS"))
                    result = first + second;

                else if(expr.contains("MINUS"))
                    result = first - second;

                else if(expr.contains("MULTIPLY"))
                    result = first * second;

                else if(expr.contains("DIVIDE"))
                    result = first / second;

                System.out.println(

                    "<script>" +

                    "alert('Result: " + result + "');" +

                    "</script>"
                );
            }

            catch(Exception e) {

                System.out.println(

                    "<script>" +

                    "alert('Calculation Error');" +

                    "</script>"
                );
            }
        }

        else {

            System.out.println(

                "<script>" +

                "alert('Syntax Error: Invalid Command');" +

                "</script>"
            );
        }
    }

    static String extractText(String tokens) {

        StringBuilder sb = new StringBuilder();

        String[] parts = tokens.split(" ");

        for(String p : parts) {

            if(p.startsWith("TEXT(")) {

                sb.append(
                    p.substring(5, p.length()-1)
                ).append(" ");
            }
        }

        return sb.toString();
    }

    static int extractFirstNumber(String expr) {

        int start = expr.indexOf("NUMBER(") + 7;
        int end = expr.indexOf(")");

        return Integer.parseInt(
            expr.substring(start, end)
        );
    }

    static int extractSecondNumber(String expr) {

        int firstEnd = expr.indexOf(")") + 1;

        int secondStart =
            expr.indexOf("NUMBER(", firstEnd) + 7;

        int secondEnd =
            expr.indexOf(")", secondStart);

        return Integer.parseInt(
            expr.substring(secondStart, secondEnd)
        );
    }
}