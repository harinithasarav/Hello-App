public class HelloApp {
    public static void main(String[] args) {

        StringBuilder nameText = new StringBuilder();

        // If no arguments are provided
        if (args.length == 0) {
            nameText.append("World");
        }
        // If arguments are provided
        else {
            for (String name : args) {
                if (nameText.length() > 0) {
                    nameText.append(", ");
                }
                nameText.append(name);
            }
        }

        System.out.println("Hello, " + nameText + "!");
    }
}