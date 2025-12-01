package org.example.GoC;

import org.example.CenterPanel.centerPanel;
import org.example.EastPanel.EastPanels;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class gameOfCraps extends JFrame {

    private gameModel game;

    private centerPanel centerPanels;

    private EastPanels eastPanels;



    //GUI stuff

    JPanel westPanel;

    public gameOfCraps() {
        game = new gameModel();
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1000, 700);
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        MenuBar menuBar = new MenuBar(this);
        eastPanels = new EastPanels(this);
        centerPanels = new centerPanel(this);
        this.setJMenuBar(menuBar);
        this.add(eastPanels, BorderLayout.EAST);
        this.add(centerPanels, BorderLayout.CENTER);
        centerPanels.getRollButton().setEnabled(false);

        JOptionPane.showMessageDialog(null, "Set Bank Balance Before Playing!", "", JOptionPane.PLAIN_MESSAGE);
        setVisible(true);


    }


    public EastPanels getEastPanels() {
        return eastPanels;
    }

    public centerPanel getCenterPanels() {
        return centerPanels;
    }

    public gameModel getGame() {
        return game;
    }

}