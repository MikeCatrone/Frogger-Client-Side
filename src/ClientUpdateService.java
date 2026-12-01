import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;
import javax.swing.SwingUtilities;

public class ClientUpdateService implements Runnable {

    private final int port;
    private final GameClient client;

    public ClientUpdateService(int port, GameClient client) {
        this.port = port;
        this.client = client;
    }

    
    @Override
    public void run() {
    	
        try (ServerSocket listener = new ServerSocket(port)) {
            while (true) {
            	
                try (Socket socket = listener.accept();
                     Scanner scanner = new Scanner(socket.getInputStream())) {
                    while (scanner.hasNextLine()) {
                        String line = scanner.nextLine().trim();
                        if (!line.isEmpty()) {
                            handleMessage(line);
                        }
                    }
                    
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    
    
    private void handleMessage(String line) {
    		System.out.println("Client received: " + line);
    	
        String[] parts = line.split("\\s+");
        if (parts.length == 0) {
            return;
        }

        if (parts[0].equals("FROG") && parts.length >= 6) {
            int x = Integer.parseInt(parts[1]);
            int y = Integer.parseInt(parts[2]);
            boolean alive = Boolean.parseBoolean(parts[3]);
            boolean onLog = Boolean.parseBoolean(parts[4]);
            int score = Integer.parseInt(parts[5]);

            SwingUtilities.invokeLater(() -> client.applyFrogState(x, y, alive, onLog, score));

        } else if (parts[0].equals("CARS") && parts.length >= 1 + 12 * 3) {
            int[] xs = new int[12];
            int[] ys = new int[12];
            boolean[] vis = new boolean[12];
            
            for (int i = 0; i < 12; i++) {
                xs[i] = Integer.parseInt(parts[1 + i * 3]);
                ys[i] = Integer.parseInt(parts[2 + i * 3]);
                vis[i] = Boolean.parseBoolean(parts[3 + i * 3]);
            }
            SwingUtilities.invokeLater(() -> client.applyCarsState(xs, ys, vis));

        } else if (parts[0].equals("LOGS") && parts.length >= 1 + 12 * 3) {
            int[] xs = new int[12];
            int[] ys = new int[12];
            boolean[] vis = new boolean[12];
            
            for (int i = 0; i < 12; i++) {
                xs[i] = Integer.parseInt(parts[1 + i * 3]);
                ys[i] = Integer.parseInt(parts[2 + i * 3]);
                vis[i] = Boolean.parseBoolean(parts[3 + i * 3]);
            }
            
            SwingUtilities.invokeLater(() -> client.applyLogsState(xs, ys, vis));
        }
    }
}
