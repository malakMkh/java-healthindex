package hospital;

public class Main {

    public static void main(String[] args) {
        HealthIndexProcessor processor = new HealthIndexProcessor();

        if (args.length == 0) {
            System.err.println("The list is empty!");
            System.exit(1);
        }

        for (String arg : args) {
            try {
                int index = Integer.parseInt(arg);
                String result = processor.process(index);
                System.out.println("Index " + index + " → " + result);
            } catch (NumberFormatException e) {
                System.err.println("Invalid integer: " + arg);
                System.exit(2);
            }
        }
    }
}
