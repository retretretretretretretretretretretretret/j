import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("enter cache cap: ");
        int cap = Integer.parseInt(scan.nextLine().trim());
        Cache<String> cache = new Cache<>(cap);
        System.out.println("a [itm]: add (append to head)");
        System.out.println("r [itm]: remove");
        System.out.println("g [idx]: get by idx");
        System.out.println("e [itm]: item exists (?)");
        System.out.println("q: quit");
        while (true) {
            System.out.print("> ");
            String line = scan.nextLine();
            if (line == null)
                break;
            String[] parts = line.trim().split("\\s+", 2);
            if (parts.length == 0 || parts[0].isEmpty())
                continue;
            String cmd = parts[0].toLowerCase();
            String arg = parts.length > 1 ? parts[1].trim() : null;

            try {
                switch (cmd) {
                    case "a":
                        if (arg == null) {
                            System.out.println("usage: a [itm]");
                            break;
                        }
                        cache.add(arg);
                        System.out.println("added " + arg);
                        break;
                    // case "r":
                    // if (arg == null) {
                    // System.out.println("usage: r [itm]");
                    // break;
                    // }
                    // System.out.println(cache.remove(arg) ? "removed" + arg : arg + "not found");
                    // break;
                    case "g":
                        if (arg == null) {
                            System.out.println("usage: g [idx]");
                            break;
                        }
                        int idx = Integer.parseInt(arg);
                        System.out.println("item[" + idx + "]: " + cache.getItemByIndex(idx));
                        break;
                    // case "e":
                    // if (arg == null) {
                    // System.out.println("usage: e [itm]");
                    // break;
                    // }
                    // System.out.println(cache.exists(arg));
                    // break;
                    case "q":
                        scan.close();
                        return;
                    default:
                        System.out.println("unknown command. your input was: " + line);
                }
            } catch (Exception ex) {
                System.out.println("error: " + ex.getMessage());
            }
            System.out.println(cache.Preview());
        }
    }

}
