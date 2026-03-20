package shadow.server;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import shadow.util.JsonUtil;
import shadow.wave.GameState;

import java.io.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Map;

public class GameServer {

    private final int port;
    private HttpServer server;

    public GameServer(int port) {
        this.port = port;
    }

    public void start() throws IOException {
        server = HttpServer.create(new InetSocketAddress(port), 0);

        server.createContext("/", new StaticHandler());
        server.createContext("/api/state", new StateHandler());
        server.createContext("/api/start-wave", new StartWaveHandler());
        server.createContext("/api/upgrade", new UpgradeHandler());
        server.createContext("/api/reset", new ResetHandler());

        server.setExecutor(java.util.concurrent.Executors.newFixedThreadPool(4));
        server.start();
        System.out.println("═══════════════════════════════════════════════════");
        System.out.println("  🗡️  SHADOW'S TOWER DEFENSE - SERVIDOR INICIADO  🗡️");
        System.out.println("═══════════════════════════════════════════════════");
        System.out.println("  Abre tu navegador en: http://localhost:" + port);
        System.out.println("  Presiona Ctrl+C para detener el servidor.");
        System.out.println("═══════════════════════════════════════════════════");
    }

    private static void sendJson(HttpExchange ex, int code, String json) throws IOException {
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        ex.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        ex.sendResponseHeaders(code, bytes.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(bytes);
        }
    }

    private static void sendHtml(HttpExchange ex, int code, byte[] bytes) throws IOException {
        ex.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        ex.sendResponseHeaders(code, bytes.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(bytes);
        }
    }

    private static String getQuery(HttpExchange ex) {
        String query = ex.getRequestURI().getQuery();
        return query == null ? "" : query;
    }

    private static String getQueryParam(HttpExchange ex, String key) {
        String query = getQuery(ex);
        for (String part : query.split("&")) {
            String[] kv = part.split("=", 2);
            if (kv.length == 2 && kv[0].equals(key)) return kv[1];
        }
        return null;
    }

    // --- Handlers ---

    static class StaticHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange ex) throws IOException {
            String path = ex.getRequestURI().getPath();
            if (path.equals("/") || path.equals("/index.html")) {
                // Try to load from ui folder next to jar, fallback to embedded
                File uiFile = new File("ui/index.html");
                byte[] bytes;
                if (uiFile.exists()) {
                    bytes = Files.readAllBytes(uiFile.toPath());
                } else {
                    // fallback: look relative to classpath
                    InputStream is = GameServer.class.getClassLoader().getResourceAsStream("ui/index.html");
                    if (is == null) {
                        sendHtml(ex, 404, "Not found".getBytes());
                        return;
                    }
                    bytes = is.readAllBytes();
                }
                sendHtml(ex, 200, bytes);
            } else {
                sendHtml(ex, 404, "Not found".getBytes());
            }
        }
    }

    static class StateHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange ex) throws IOException {
            Map<String, Object> state = GameState.getInstance().getStateSnapshot();
            sendJson(ex, 200, JsonUtil.toJson(state));
        }
    }

    static class StartWaveHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange ex) throws IOException {
            GameState.getInstance().startWave();
            sendJson(ex, 200, "{\"status\":\"ok\"}");
        }
    }

    static class UpgradeHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange ex) throws IOException {
            String decorator = getQueryParam(ex, "name");
            if (decorator == null || decorator.isEmpty()) {
                sendJson(ex, 400, "{\"error\":\"Missing name param\"}");
                return;
            }
            String result = GameState.getInstance().applyDecorator(decorator);
            String status = result.startsWith("OK:") ? "ok" : "error";
            String msg = result.startsWith("OK:") ? result.substring(3) : result;
            sendJson(ex, 200, "{\"status\":\"" + status + "\",\"message\":" + JsonUtil.toJson(msg) + "}");
        }
    }

    static class ResetHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange ex) throws IOException {
            GameState.getInstance().reset();
            sendJson(ex, 200, "{\"status\":\"ok\"}");
        }
    }
}
