package tictictic;

import javax.swing.*;
import java.awt.*;


public class StatisticsFrame extends JFrame {
	 
    public StatisticsFrame(Player player) {
        PlayerService playerService = new PlayerService();
 
        Player freshData = playerService.getPlayerById(player.getId());
        if (freshData == null) {
            freshData = player; // fallback if the database call fails
        }
 
        setTitle("My Statistics - " + freshData.getUsername());
        setSize(300, 260);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
 
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
 
        panel.add(new JLabel("Username:"));
        panel.add(new JLabel(freshData.getUsername()));
 
        panel.add(new JLabel("Wins:"));
        panel.add(new JLabel(String.valueOf(freshData.getWins())));
 
        panel.add(new JLabel("Losses:"));
        panel.add(new JLabel(String.valueOf(freshData.getLosses())));
 
        panel.add(new JLabel("Draws:"));
        panel.add(new JLabel(String.valueOf(freshData.getDraws())));
 
        panel.add(new JLabel("Score:"));
        panel.add(new JLabel(String.valueOf(freshData.getScore())));
 
        add(panel);
    }
}
