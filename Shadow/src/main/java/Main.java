import shadow.server.GameServer;

public class Main {
    public static void main(String[] args) throws Exception {
        int port = 8080;
        if (args.length > 0) {
            try { port = Integer.parseInt(args[0]); } catch (Exception ignored) {}
        }
        GameServer server = new GameServer(port);
        server.start();
        // Keep alive
        Thread.currentThread().join();
    }
}
