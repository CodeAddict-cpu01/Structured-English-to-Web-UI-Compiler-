public class CodeGenerator {

    public String generateBox(String color) {
        return "<div style='width:100px;height:100px;background-color:" 
               + color + ";'></div>";
    }

    public String changeBackground(String color) {
        return "<script>document.body.style.backgroundColor='" + color + "';</script>";
    }
}