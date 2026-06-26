package tictictic;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.util.List;

public class TopScorersFrame extends JFrame {
	 
    private JTable table;
 
    public TopScorersFrame() {
        PlayerService playerService = new PlayerService();
 
        setTitle("Top 5 Scorers");
        setSize(480, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
 
        String[] columns = {"Username", "Wins", "Losses", "Draws", "Score"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
 
        List<Player> topPlayers = playerService.getTopFiveScorers();
        for (Player p : topPlayers) {
            model.addRow(new Object[]{
                    p.getUsername(),
                    p.getWins(),
                    p.getLosses(),
                    p.getDraws(),
                    p.getScore()
            });
        }
 
        table = new JTable(model);
        table.setEnabled(false); // read-only table
        add(new JScrollPane(table));
    }
}
