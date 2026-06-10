import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;



public class GUI implements ActionListener {
    JFrame frame;
    JPanel panel;
    JPanel fillerPanel;
    JLabel label;

    JButton cookieButton;
    JButton upgradeButton1;
    JButton upgradeButton2;

    {
        new JButton("MULTICOOK");
    }

    JButton upgradeButton3;

    {
        new JButton("MORE");
    }

    JButton upgradeButton4;

    {
        new JButton("INEVITABLE");
    }

    JButton upgradeButton5;

    {
        new JButton("IMPOSSIBLE");
    }

    JButton upgradeButton6;
    JButton upgradeButton7;

    {
        new JButton("GAMEBREAKER(Literally)");
        new JButton("LOOPER");
    }

    JButton upgradeButton8;

    {
        new JButton("TRUECOOKER");
    }

    JButton upgradeButton9;

    {
        new JButton("DIVINE");
    }

    Game cookies;
    ActionListener guiUpdate;
    Timer updateTimer;



    public GUI() {
        this.cookies = new Game();


        frame = new JFrame();
        panel = new JPanel();
        fillerPanel = new JPanel();

        ImageIcon spongebob = new ImageIcon("src/Pics/oh word.jpeg");
        Image img = spongebob.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        upgradeButton2 = new JButton("MULTICOOK", spongebob);
        upgradeButton2.setBackground(Color.LIGHT_GRAY);

        ImageIcon Heaven = new ImageIcon("src/Pics/Ultimate.jpeg");
        Image instance = Heaven.getImage().getScaledInstance(80,80,Image.SCALE_SMOOTH);
        upgradeButton3 = new JButton("MORE", Heaven);
        upgradeButton3.setBackground(Color.gray);
        ImageIcon BART = new ImageIcon("src/Pics/BART.jpeg");
        Image in = BART.getImage().getScaledInstance(80,80,Image.SCALE_SMOOTH);
        upgradeButton1 = new JButton("MONEY", BART);
        upgradeButton1.setBackground(Color.CYAN);
        ImageIcon HEAD = new ImageIcon("src/Pics/HEAD.jpeg");
        Image i = HEAD.getImage().getScaledInstance(80,80,Image.SCALE_SMOOTH);

        upgradeButton4 = new JButton("INEVITABLE", HEAD);
        upgradeButton4.setBackground(Color.WHITE);
        upgradeButton5 = new JButton("IMPOSSIBLE");
        upgradeButton5.setBackground(Color.ORANGE);
        upgradeButton6 = new JButton("GAMEBREAKER(Literally)");
        upgradeButton6.setBackground(Color.RED);
        upgradeButton7 = new JButton("LOOPER");
        upgradeButton7.setBackground(Color.MAGENTA);
        upgradeButton8 = new JButton("TRUECOOKER");
        upgradeButton8.setBackground(Color.GREEN);
        upgradeButton9 = new JButton("DIVINE");
        upgradeButton9.setBackground(Color.BLACK);











        JLabel cost1 = new JLabel("Upgrade Cost: " + cookies.upgrade1Cost);
        JLabel cost2 = new JLabel("Upgrade Cost: " + cookies.upgrade2Cost);
        JLabel cost3 = new JLabel("Upgrade Cost: " + cookies.upgrade3Cost);
        JLabel cost4 = new JLabel("Upgrade Cost: " + cookies.upgrade4Cost);
        JLabel cost5 = new JLabel("Upgrade Cost: " + cookies.upgrade5Cost);
        JLabel cost6 = new JLabel("Upgrade Cost: " + cookies.upgrade6Cost);
        JLabel cost7 = new JLabel("Upgrade Cost: " + cookies.upgrade7Cost);
        JLabel cost8 = new JLabel("Upgrade Cost: " + cookies.upgrade8Cost);
        JLabel cost9 = new JLabel("Upgrade Cost: " + cookies.upgrade9Cost);
        cookieButton = new JButton("COOKIE");
        label = new JLabel("Cookies: 0");
        panel.add(cost1);
        panel.add(cost2);
        panel.add(cost3);
        panel.add(cost4);
        panel.add(cost5);
        panel.add(cost6);
        panel.add(cost7);
        panel.add(cost8);
        panel.add(cost9);
        panel.add(label);

        cookieButton.addActionListener(this);
        upgradeButton1.addActionListener(_ -> cookies.buyUpgrade1());
        upgradeButton2.addActionListener(_ -> cookies.buyUpgrade2());
        upgradeButton3.addActionListener(_ -> cookies.buyUpgrade3());
        upgradeButton4.addActionListener(_-> cookies.buyUpgrade4());
        upgradeButton5.addActionListener(_-> cookies.buyUpgrade5());
        upgradeButton6.addActionListener(_-> cookies.buyUpgrade6());
        upgradeButton7.addActionListener(_-> cookies.buyUpgrade7());
        upgradeButton8.addActionListener(_-> cookies.buyUpgrade8());
        upgradeButton9.addActionListener(_-> cookies.buyUpgrade9());
        guiUpdate = _ -> {



            label.setText("Cookies: " + cookies.cookieCounter);
            cost1.setText("Upgrade Cost: " + cookies.upgrade1Cost);
            cost2.setText("Upgrade Cost: " + cookies.upgrade2Cost);
            cost3.setText("Upgrade Cost: " + cookies.upgrade3Cost);
            cost4.setText("Upgrade Cost: " + cookies.upgrade4Cost);
            cost5.setText("Upgrade Cost: " + cookies.upgrade5Cost);
            cost6.setText("Upgrade Cost: " + cookies.upgrade6Cost);
            cost7.setText("Upgrade Cost: " + cookies.upgrade7Cost);
            cost8.setText("Upgrade Cost: " + cookies.upgrade8Cost);
            cost9.setText("Upgrade Cost: " + cookies.upgrade9Cost);
        };


        updateTimer = new Timer(500, guiUpdate);
        updateTimer.start();

        panel.setSize(900,600);
        panel.setLayout(new GridLayout(2,10));
        panel.add(cost1);
        panel.add(cost2);
        panel.add(cost3);
        panel.add(cost4);
        panel.add(cost5);
        panel.add(cost6);
        panel.add(cost7);
        panel.add(cost8);
        panel.add(cost9);
        panel.add(cookieButton);
        panel.add(upgradeButton1);
        panel.add(upgradeButton2);
        panel.add(upgradeButton3);
        panel.add(upgradeButton4);
        panel.add(upgradeButton5);
        panel.add(upgradeButton6);
        panel.add(upgradeButton7);
        panel.add(upgradeButton8);
        panel.add(upgradeButton9);


        panel.setBackground(Color.YELLOW);


        fillerPanel.setSize(1000,1000);
        fillerPanel.setBackground(Color.YELLOW);


        frame.setLayout(new GridLayout(2,10,5,3));
        frame.add(panel);
        frame.add(fillerPanel, BorderLayout.CENTER);


        frame.setSize(1000,1000);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        cookies.click();
        label.setText("cookies: " + cookies.cookieCounter);
    }


    static void main(String[] ignoredArgs) {
        SwingUtilities.invokeLater(GUI::new);
    }
}
