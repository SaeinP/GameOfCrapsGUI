package org.example.EastPanel;

import org.example.GoC.gameOfCraps;

import javax.swing.*;
import java.awt.*;

public class EastPanels extends JPanel {
    JPanel eastPanel;



    private betsPanel bets;
    private bankPanel bank;

    private gameOfCraps gameRef;

    public EastPanels(gameOfCraps game){
        gameRef = game;

        this.setMaximumSize(new Dimension(200, 600));
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.add(Box.createVerticalStrut(20));
        bank = new bankPanel(this);

        bets = new betsPanel(this);
        bets.disableAllFields();



        this.add(bank);
        this.add(Box.createVerticalStrut(20));
        this.add(bets);
        bank.setAlignmentX(Component.CENTER_ALIGNMENT);
        bets.setAlignmentX(Component.CENTER_ALIGNMENT);


    }

    private void eastPanel(){
        //eastPanel = new JPanel();







    }

    gameOfCraps getGameRef() {
        return gameRef;
    }

    public betsPanel getBets() {
        return bets;
    }

    public bankPanel getBank() {
        return bank;
    }


}
