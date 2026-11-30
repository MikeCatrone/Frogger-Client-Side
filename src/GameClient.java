import java.awt.Color;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class GameClient extends JFrame implements KeyListener, ActionListener {

    final static int CLIENT_PORT = 5656;
    final static int SERVER_PORT = 5556;

    private Character1 character1; // The Frog

    private Container content;

    private JLabel character1Label, car1Label, log1Label, car2Label, log2Label, car3Label, car4Label, car5Label, car6Label, car7Label, car8Label, car9Label, car10Label, car11Label, car12Label,
            log3Label, log4Label, log5Label, log6Label, log7Label, log8Label, log9Label, log10Label, log11Label, log12Label;

    
    private ImageIcon character1Image, car1Image, log1Image, car2Image, log2Image, car3Image, car4Image, car5Image, car6Image, car7Image, car8Image, car9Image, car10Image, car11Image, car12Image,
            log3Image, log4Image, log5Image, log6Image, log7Image, log8Image, log9Image, log10Image, log11Image, log12Image;

    
    private JLabel backgroundLabel;
    private ImageIcon backgroundImage;

    
    private JButton startButton, visibilityButton;

    private Character2[] carRow1;
    private Character2[] carRow2;
    private Character2[] carRow3;

    private Character2[] logRow1;
    private Character2[] logRow2;
    private Character2[] logRow3;

    
    
    public GameClient() {
        super("Box Chase");

        carRow1 = new Character2[4];
        carRow2 = new Character2[4];
        carRow3 = new Character2[4];

        for (int i = 0; i < 4; i++) {
            carRow1[i] = new Character2();
            carRow2[i] = new Character2();
            carRow3[i] = new Character2();
        }

        
        logRow1 = new Character2[4];
        logRow2 = new Character2[4];
        logRow3 = new Character2[4];

        for (int i = 0; i < 4; i++) {
            logRow1[i] = new Character2();
            logRow2[i] = new Character2();
            logRow3[i] = new Character2();
        }

        
        character1 = new Character1();

        content = getContentPane();
        setSize(GameProperties.SCREEN_WIDTH, GameProperties.SCREEN_HEIGHT);
        content.setBackground(Color.GRAY);
        setLayout(null);

        
        // Frogger
        character1.setSpriteX(345);
        character1.setSpriteY(920);
        character1.setSpriteWidth(50);
        character1.setSpriteHeight(50);
        character1.setSpriteImage("frogger1.png");

        
        character1Label = new JLabel();
        character1Image = new ImageIcon(getClass().getResource("images/" + character1.getSpriteImage()));
        character1Label.setIcon(character1Image);
        character1Label.setSize(character1.getSpriteWidth(), character1.getSpriteHeight());
        character1Label.setLocation(character1.getSpriteX(), character1.getSpriteY());

        // Cars - Row 1
        carRow1[0].setSpriteX(15);  carRow1[0].setSpriteY(840);
        carRow1[1].setSpriteX(180); carRow1[1].setSpriteY(840);
        carRow1[2].setSpriteX(360); carRow1[2].setSpriteY(840);
        carRow1[3].setSpriteX(620); carRow1[3].setSpriteY(840);

        
        car1Label = new JLabel(); car1Image = new ImageIcon(getClass().getResource("images/car1.png"));
        car1Label.setIcon(car1Image); car1Label.setSize(50, 50); car1Label.setLocation(carRow1[0].getSpriteX(), carRow1[0].getSpriteY());

        
        car2Label = new JLabel(); car2Image = new ImageIcon(getClass().getResource("images/car1.png"));
        car2Label.setIcon(car2Image); car2Label.setSize(50, 50); car2Label.setLocation(carRow1[1].getSpriteX(), carRow1[1].getSpriteY());

        
        car3Label = new JLabel(); car3Image = new ImageIcon(getClass().getResource("images/car1.png"));
        car3Label.setIcon(car3Image); car3Label.setSize(50, 50); car3Label.setLocation(carRow1[2].getSpriteX(), carRow1[2].getSpriteY());

        
        car4Label = new JLabel(); car4Image = new ImageIcon(getClass().getResource("images/car1.png"));
        car4Label.setIcon(car4Image); car4Label.setSize(50, 50); car4Label.setLocation(carRow1[3].getSpriteX(), carRow1[3].getSpriteY());

        
        JLabel[] r1Labels = {car1Label, car2Label, car3Label, car4Label};
        for (int i = 0; i < 4; i++) {
            carRow1[i].setSpriteWidth(50); carRow1[i].setSpriteHeight(50);
            carRow1[i].setSpriteImage("car1.png"); carRow1[i].setMoving(false); carRow1[i].setVisible(true);
            carRow1[i].setCharacter2Label(r1Labels[i]); carRow1[i].setCharacter1(character1); carRow1[i].setCharacter1label(character1Label);
        }

        
        // Cars - Row 2
        carRow2[0].setSpriteX(620); carRow2[0].setSpriteY(690);
        carRow2[1].setSpriteX(440); carRow2[1].setSpriteY(690);
        carRow2[2].setSpriteX(260); carRow2[2].setSpriteY(690);
        carRow2[3].setSpriteX(60);  carRow2[3].setSpriteY(690);

        
        car5Label = new JLabel(); car5Image = new ImageIcon(getClass().getResource("images/car1.png"));
        car5Label.setIcon(car5Image); car5Label.setSize(50, 50); car5Label.setLocation(carRow2[0].getSpriteX(), carRow2[0].getSpriteY());

        
        car6Label = new JLabel(); car6Image = new ImageIcon(getClass().getResource("images/car1.png"));
        car6Label.setIcon(car6Image); car6Label.setSize(50, 50); car6Label.setLocation(carRow2[1].getSpriteX(), carRow2[1].getSpriteY());

        
        car7Label = new JLabel(); car7Image = new ImageIcon(getClass().getResource("images/car1.png"));
        car7Label.setIcon(car7Image); car7Label.setSize(50, 50); car7Label.setLocation(carRow2[2].getSpriteX(), carRow2[2].getSpriteY());

        
        car8Label = new JLabel(); car8Image = new ImageIcon(getClass().getResource("images/car1.png"));
        car8Label.setIcon(car8Image); car8Label.setSize(50, 50); car8Label.setLocation(carRow2[3].getSpriteX(), carRow2[3].getSpriteY());

        
        JLabel[] r2Labels = {car5Label, car6Label, car7Label, car8Label};
        for (int i = 0; i < 4; i++) {
            carRow2[i].setSpriteWidth(50); carRow2[i].setSpriteHeight(50);
            carRow2[i].setSpriteImage("car1.png"); carRow2[i].setMoving(false); carRow2[i].setVisible(true);
            carRow2[i].setCharacter2Label(r2Labels[i]); carRow2[i].setCharacter1(character1); carRow2[i].setCharacter1label(character1Label);
            carRow2[i].setReverse(true);
        }

        
        // Cars - Row 3
        carRow3[0].setSpriteX(60);  carRow3[0].setSpriteY(530);
        carRow3[1].setSpriteX(220); carRow3[1].setSpriteY(530);
        carRow3[2].setSpriteX(410); carRow3[2].setSpriteY(530);
        carRow3[3].setSpriteX(620); carRow3[3].setSpriteY(530);

        
        car9Label = new JLabel(); car9Image = new ImageIcon(getClass().getResource("images/car1.png"));
        car9Label.setIcon(car9Image); car9Label.setSize(50, 50); car9Label.setLocation(carRow3[0].getSpriteX(), carRow3[0].getSpriteY());

        
        car10Label = new JLabel(); car10Image = new ImageIcon(getClass().getResource("images/car1.png"));
        car10Label.setIcon(car10Image); car10Label.setSize(50, 50); car10Label.setLocation(carRow3[1].getSpriteX(), carRow3[1].getSpriteY());

        
        car11Label = new JLabel(); car11Image = new ImageIcon(getClass().getResource("images/car1.png"));
        car11Label.setIcon(car11Image); car11Label.setSize(50, 50); car11Label.setLocation(carRow3[2].getSpriteX(), carRow3[2].getSpriteY());

        
        car12Label = new JLabel(); car12Image = new ImageIcon(getClass().getResource("images/car1.png"));
        car12Label.setIcon(car12Image); car12Label.setSize(50, 50); car12Label.setLocation(carRow3[3].getSpriteX(), carRow3[3].getSpriteY());

        
        JLabel[] r3Labels = {car9Label, car10Label, car11Label, car12Label};
        for (int i = 0; i < 4; i++) {
            carRow3[i].setSpriteWidth(50); carRow3[i].setSpriteHeight(50);
            carRow3[i].setSpriteImage("car1.png"); carRow3[i].setMoving(false); carRow3[i].setVisible(true);
            carRow3[i].setCharacter2Label(r3Labels[i]); carRow3[i].setCharacter1(character1); carRow3[i].setCharacter1label(character1Label);
        }

        
        // Logs - Row 1
        logRow1[0].setSpriteX(650); logRow1[0].setSpriteY(400);
        logRow1[1].setSpriteX(420); logRow1[1].setSpriteY(400);
        logRow1[2].setSpriteX(220); logRow1[2].setSpriteY(400);
        logRow1[3].setSpriteX(20);  logRow1[3].setSpriteY(400);

        
        log1Label = new JLabel(); log1Image = new ImageIcon(getClass().getResource("images/log1.png"));
        log1Label.setIcon(log1Image); log1Label.setSize(150, 50); log1Label.setLocation(logRow1[0].getSpriteX(), logRow1[0].getSpriteY());

        
        log2Label = new JLabel(); log2Image = new ImageIcon(getClass().getResource("images/log1.png"));
        log2Label.setIcon(log2Image); log2Label.setSize(150, 50); log2Label.setLocation(logRow1[1].getSpriteX(), logRow1[1].getSpriteY());

        
        log3Label = new JLabel(); log3Image = new ImageIcon(getClass().getResource("images/log1.png"));
        log3Label.setIcon(log3Image); log3Label.setSize(150, 50); log3Label.setLocation(logRow1[2].getSpriteX(), logRow1[2].getSpriteY());

        
        log4Label = new JLabel(); log4Image = new ImageIcon(getClass().getResource("images/log1.png"));
        log4Label.setIcon(log4Image); log4Label.setSize(150, 50); log4Label.setLocation(logRow1[3].getSpriteX(), logRow1[3].getSpriteY());

        
        JLabel[] l1Labels = {log1Label, log2Label, log3Label, log4Label};
        for (int i = 0; i < 4; i++) {
            logRow1[i].setSpriteWidth(150); logRow1[i].setSpriteHeight(50);
            logRow1[i].setSpriteImage("log1.png"); logRow1[i].setMoving(false); logRow1[i].setVisible(true); logRow1[i].setSleepTime(400);
            logRow1[i].setCharacter2Label(l1Labels[i]); logRow1[i].setCharacter1(character1); logRow1[i].setCharacter1label(character1Label);
        }

        
        // Logs - Row 2
        logRow2[0].setSpriteX(620); logRow2[0].setSpriteY(325);
        logRow2[1].setSpriteX(420); logRow2[1].setSpriteY(325);
        logRow2[2].setSpriteX(220); logRow2[2].setSpriteY(325);
        logRow2[3].setSpriteX(20);  logRow2[3].setSpriteY(325);

        
        log5Label = new JLabel(); log5Image = new ImageIcon(getClass().getResource("images/log1.png"));
        log5Label.setIcon(log5Image); log5Label.setSize(150, 50); log5Label.setLocation(logRow2[0].getSpriteX(), logRow2[0].getSpriteY());

        
        log6Label = new JLabel(); log6Image = new ImageIcon(getClass().getResource("images/log1.png"));
        log6Label.setIcon(log6Image); log6Label.setSize(150, 50); log6Label.setLocation(logRow2[1].getSpriteX(), logRow2[1].getSpriteY());

        
        log7Label = new JLabel(); log7Image = new ImageIcon(getClass().getResource("images/log1.png"));
        log7Label.setIcon(log7Image); log7Label.setSize(150, 50); log7Label.setLocation(logRow2[2].getSpriteX(), logRow2[2].getSpriteY());

        
        log8Label = new JLabel(); log8Image = new ImageIcon(getClass().getResource("images/log1.png"));
        log8Label.setIcon(log8Image); log8Label.setSize(150, 50); log8Label.setLocation(logRow2[3].getSpriteX(), logRow2[3].getSpriteY());

        
        JLabel[] l2Labels = {log5Label, log6Label, log7Label, log8Label};
        for (int i = 0; i < 4; i++) {
            logRow2[i].setSpriteWidth(150); logRow2[i].setSpriteHeight(50);
            logRow2[i].setSpriteImage("log1.png"); logRow2[i].setMoving(false); logRow2[i].setVisible(true); logRow2[i].setSleepTime(300);
            logRow2[i].setCharacter2Label(l2Labels[i]); logRow2[i].setCharacter1(character1); logRow2[i].setCharacter1label(character1Label);
            logRow2[i].setReverse(true);
        }

        
        
        // Logs - Row 3
        logRow3[0].setSpriteX(620); logRow3[0].setSpriteY(250);
        logRow3[1].setSpriteX(420); logRow3[1].setSpriteY(250);
        logRow3[2].setSpriteX(220); logRow3[2].setSpriteY(250);
        logRow3[3].setSpriteX(30);  logRow3[3].setSpriteY(250);

        
        log9Label = new JLabel(); log9Image = new ImageIcon(getClass().getResource("images/log1.png"));
        log9Label.setIcon(log9Image); log9Label.setSize(150, 50); log9Label.setLocation(logRow3[0].getSpriteX(), logRow3[0].getSpriteY());

        
        log10Label = new JLabel(); log10Image = new ImageIcon(getClass().getResource("images/log1.png"));
        log10Label.setIcon(log10Image); log10Label.setSize(150, 50); log10Label.setLocation(logRow3[1].getSpriteX(), logRow3[1].getSpriteY());

        
        log11Label = new JLabel(); log11Image = new ImageIcon(getClass().getResource("images/log1.png"));
        log11Label.setIcon(log11Image); log11Label.setSize(150, 50); log11Label.setLocation(logRow3[2].getSpriteX(), logRow3[2].getSpriteY());

        
        log12Label = new JLabel(); log12Image = new ImageIcon(getClass().getResource("images/log1.png"));
        log12Label.setIcon(log12Image); log12Label.setSize(150, 50); log12Label.setLocation(logRow3[3].getSpriteX(), logRow3[3].getSpriteY());

        
        JLabel[] l3Labels = {log9Label, log10Label, log11Label, log12Label};
        for (int i = 0; i < 4; i++) {
            logRow3[i].setSpriteWidth(150); logRow3[i].setSpriteHeight(50);
            logRow3[i].setSpriteImage("log1.png"); logRow3[i].setMoving(false); logRow3[i].setVisible(true); logRow3[i].setSleepTime(400);
            logRow3[i].setCharacter2Label(l3Labels[i]); logRow3[i].setCharacter1(character1); logRow3[i].setCharacter1label(character1Label);
        }

        
        // Background
        backgroundLabel = new JLabel();
        backgroundImage = new ImageIcon(getClass().getResource("images/froggerBackground2.png"));
        backgroundLabel.setIcon(backgroundImage);
        backgroundLabel.setSize(824, 977);
        backgroundLabel.setLocation(0, 0);

        
        // Buttons
        startButton = new JButton("START");
        startButton.setSize(100, 100);
        startButton.setLocation(GameProperties.SCREEN_WIDTH - 100, GameProperties.SCREEN_HEIGHT - 130);
        startButton.setFocusable(false);

        
        visibilityButton = new JButton("HIDE");
        visibilityButton.setSize(100, 50);
        visibilityButton.setLocation(GameProperties.SCREEN_WIDTH - 100, GameProperties.SCREEN_HEIGHT - 180);
        visibilityButton.setFocusable(false);

        
        startButton.addActionListener(this);
        visibilityButton.addActionListener(this);

        
        Character2[] allSprites = getAllClientCarsAndLogs();
        for (Character2 item : allSprites) {
            item.setStartButton(startButton);
        }

        
        // Populate screen
        content.add(character1Label);

        
        for (JLabel lbl : r1Labels) content.add(lbl);
        for (JLabel lbl : r2Labels) content.add(lbl);
        for (JLabel lbl : r3Labels) content.add(lbl);

        for (JLabel lbl : l1Labels) content.add(lbl);
        for (JLabel lbl : l2Labels) content.add(lbl);
        for (JLabel lbl : l3Labels) content.add(lbl);

        
        content.add(startButton);
        content.add(visibilityButton);
        content.add(backgroundLabel);

        content.addKeyListener(this);
        content.setFocusable(true);

        
        // Start listener on port 5656
        Thread listenerThread = new Thread(new ClientUpdateService(CLIENT_PORT, this));
        listenerThread.setDaemon(true);
        listenerThread.start();

        
        // Start polling threads for frog, cars, and logs
        startPollingThread("GETFROG", 100);
        startPollingThread("GETCARS", 120);
        startPollingThread("GETLOGS", 120);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    
    private void startPollingThread(String queryCommand, int intervalMs) {
        Thread pollThread = new Thread(() -> {
            while (true) {
                sendCommandToServer(queryCommand);
                try {
                    Thread.sleep(intervalMs);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });
        pollThread.setDaemon(true);
        pollThread.start();
    }

    
    
    public void sendCommandToServer(String command) {
        if (command == null || command.trim().isEmpty()) {
            return;
        }
        try (Socket s = new Socket("localhost", SERVER_PORT);
             PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {
            out.println(command.trim());
        } catch (IOException e) {
            // Server may not be started yet; avoid flooding console
        }
    }

    
    
    public void applyFrogState(int x, int y, boolean alive, boolean onLog, int score) {
        character1.setSpriteX(x);
        character1.setSpriteY(y);
        character1.setAlive(alive);
        character1.setOnLog(onLog);
        GameProperties.SCORE = score;
        character1Label.setLocation(x, y);
    }

    
    
    public void applyCarsState(int[] xs, int[] ys, boolean[] vis) {
        Character2[] cars = {
            carRow1[0], carRow1[1], carRow1[2], carRow1[3],
            carRow2[0], carRow2[1], carRow2[2], carRow2[3],
            carRow3[0], carRow3[1], carRow3[2], carRow3[3]
        };
        applySpriteArray(cars, xs, ys, vis);
    }

    
    
    public void applyLogsState(int[] xs, int[] ys, boolean[] vis) {
        Character2[] logs = {
            logRow1[0], logRow1[1], logRow1[2], logRow1[3],
            logRow2[0], logRow2[1], logRow2[2], logRow2[3],
            logRow3[0], logRow3[1], logRow3[2], logRow3[3]
        };
        applySpriteArray(logs, xs, ys, vis);
    }

    
    
    private void applySpriteArray(Character2[] items, int[] xs, int[] ys, boolean[] vis) {
        for (int i = 0; i < items.length; i++) {
            items[i].setSpriteX(xs[i]);
            items[i].setSpriteY(ys[i]);
            items[i].setVisible(vis[i]);
            JLabel lbl = items[i].getCharacter2Label();
            if (lbl != null) {
                lbl.setLocation(xs[i], ys[i]);
                lbl.setVisible(vis[i]);
            }
        }
    }

    
    
    private Character2[] getAllClientCarsAndLogs() {
        return new Character2[] {
            carRow1[0], carRow1[1], carRow1[2], carRow1[3],
            carRow2[0], carRow2[1], carRow2[2], carRow2[3],
            carRow3[0], carRow3[1], carRow3[2], carRow3[3],
            logRow1[0], logRow1[1], logRow1[2], logRow1[3],
            logRow2[0], logRow2[1], logRow2[2], logRow2[3],
            logRow3[0], logRow3[1], logRow3[2], logRow3[3]
        };
    }

    
    
    public static void main(String[] args) {
        GameClient myGame = new GameClient();
        myGame.setVisible(true);
    }

    
    @Override
    public void keyTyped(KeyEvent e) {
    }

    
    
    @Override
    public void keyPressed(KeyEvent e) {
        String command = null;
        
        switch (e.getKeyCode()) {
        
            case KeyEvent.VK_UP:
                command = "MOVEFROG UP";
                break;
                
            case KeyEvent.VK_DOWN:
                command = "MOVEFROG DOWN";
                break;
                
            case KeyEvent.VK_LEFT:
                command = "MOVEFROG LEFT";
                break;
                
            case KeyEvent.VK_RIGHT:
                command = "MOVEFROG RIGHT";
                break;
                
            default:
                break;
                
        }
        if (command != null) {
            sendCommandToServer(command);
        }
    }

    
    
    @Override
    public void keyReleased(KeyEvent e) {
    }

    
    
    @Override
    
    // Leftover test code from class
    
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == visibilityButton) {
            boolean currentlyVisible = Boolean.TRUE.equals(carRow1[0].getVisible());
            if (currentlyVisible) {
                sendCommandToServer("HIDETARDIS");
                visibilityButton.setText("SHOW");
                
            } else {
            	
                sendCommandToServer("SHOWTARDIS");
                visibilityButton.setText("HIDE");
            }
        } else if (e.getSource() == startButton) {
            if (startButton.getText().equals("START")) {
                sendCommandToServer("STARTGAME");
                startButton.setText("STOP");
                
            } else if (startButton.getText().equals("STOP")) {
                character1.setAlive(false);
                sendCommandToServer("ENDGAME");
                startButton.setText("START");
                
            }
        }
    }
    
    
}

