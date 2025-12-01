package org.example.CenterPanel;

import org.example.GoC.gameOfCraps;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;
import java.util.Random;

public class centerPanel extends JPanel {

    private gameOfCraps gameRef;
    private currentRoll roll;
    private JPanel rollPanel;

    private JPanel pointButton;

    private JButton rollButton;

    private JTextField point;

    private JLabel pointLabel;

    public centerPanel(gameOfCraps gameOfCraps) {
        gameRef = gameOfCraps;

        this.setMaximumSize(new Dimension(400, 600));
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        rollButton = new JButton("Roll Dice");
        rollPanel = new JPanel();
        pointButton = new JPanel();
        point = new JTextField(1);
        point.setEditable(false);

        pointLabel = new JLabel("Point: ");

        rollPanel.setLayout(new BoxLayout(rollPanel, BoxLayout.X_AXIS));
        rollPanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        rollPanel.setMaximumSize(new Dimension(300, 600));
        rollPanel.setPreferredSize(new Dimension(300, 600));

        roll = new currentRoll(this);
        pointButton.add(Box.createVerticalStrut(20));
        pointButton.add(rollButton);
        pointButton.add(pointLabel);
        pointButton.add(point);
        pointButton.setLayout(new BoxLayout(pointButton, BoxLayout.Y_AXIS));
        pointButton.setMaximumSize(new Dimension(260, 90));
        pointButton.setPreferredSize(new Dimension(260, 90));
        rollPanel.add(pointButton);
        rollPanel.add(roll);

        this.add(Box.createVerticalStrut(40));
        this.add(rollPanel);
        addListeners();
        this.add(Box.createVerticalStrut(40));

    }

    void addListeners(){
        rollButton.addActionListener(e -> {
            if(gameRef.getGame().getBet() > 0) {
                gameRef.getEastPanels().getBets().disableAllFields();
                gameRef.getGame().checkGame();
                roll.setDicetwoField(gameRef.getGame().getRolldos());
                roll.setDiceOneField(gameRef.getGame().getRolluno());
                roll.setTotalField(gameRef.getGame().getRolluno() + gameRef.getGame().getRolldos());
                if(gameRef.getGame().getTimesRolled() == 1){
                    point.setText(String.valueOf(gameRef.getGame().getRolluno() + gameRef.getGame().getRolldos()));
                }

                if((gameRef.getGame().getWin().equals("Hse")) || (gameRef.getGame().getWin().equals("Plyr"))) {
                    rollButton.setEnabled(false);
                    if(gameRef.getGame().getWin().equals("Hse")){
                        JOptionPane.showMessageDialog(null, "You Lose!", "Loser", JOptionPane.WARNING_MESSAGE);
                    } else  if (gameRef.getGame().getWin().equals("Plyr")) {
                        JOptionPane.showMessageDialog(null, "You Win!", "Winner", JOptionPane.WARNING_MESSAGE);
                    }
                    gameRef.getEastPanels().getBank().getBankField().setText(String.valueOf(gameRef.getGame().getBank()));
                }
            } else {
                JOptionPane.showMessageDialog(null, "Set a Bet this Ain't Monopoly!", "", JOptionPane.PLAIN_MESSAGE);
            }

        });

    }

    public JButton getRollButton() {
        return rollButton;
    }

    public JTextField getPointField() {
        return point;

    }

    public currentRoll getRoll() {
        return roll;
    }

}
