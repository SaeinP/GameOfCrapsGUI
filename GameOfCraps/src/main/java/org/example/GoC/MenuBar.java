package org.example.GoC;

import javax.swing.*;
import java.awt.event.KeyEvent;

public class MenuBar extends JMenuBar {
    //menu Stuff
    private JMenuBar menuBar;
    private JMenu gameMenu;
    private JMenuItem startGame;
    private JMenuItem resetGame;
    private JMenuItem exitGame;
    private JMenu helpMenu;
    private JMenuItem aboutGame;
    private JMenuItem rules;
    private JMenuItem shortcuts;
    private gameOfCraps gameRef;


    public MenuBar(gameOfCraps game) {
        addMenu();
        gameRef = game;
    }

    private void addMenu(){

        gameMenu = new JMenu("Game");

        helpMenu = new JMenu("Help");
        helpMenu.setMnemonic('H');
        gameMenu.setMnemonic('G');


        this.add(gameMenu);
        addGameMenuItems();
        addHelpMenuItems();
        addListeners();
        this.add(helpMenu);



    }

    private void addGameMenuItems(){
        startGame = new JMenuItem("Start");
        resetGame = new JMenuItem("Reset");
        exitGame = new JMenuItem("Exit");
        gameMenu.add(startGame);
        startGame.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, KeyEvent.CTRL_DOWN_MASK));
        gameMenu.add(resetGame);
        resetGame.setEnabled(false);
        gameMenu.add(exitGame);



    }

    private void addHelpMenuItems(){
        aboutGame = new JMenuItem("About");
        rules = new JMenuItem("Rules");
        shortcuts = new JMenuItem("Shortcuts");

        helpMenu.add(aboutGame);
        helpMenu.add(rules);
        helpMenu.add(shortcuts);


    }

    private void addListeners(){
        startGame.addActionListener(e -> {
            if(gameRef.getGame().getBank() > 0) {
                gameRef.getEastPanels().getBets().enableAllFields();
                gameRef.getCenterPanels().getRollButton().setEnabled(true);
                resetGame.setEnabled(true);
                startGame.setEnabled(false);
            } else {
                JOptionPane.showMessageDialog(gameMenu, "You need to set your Bank with a valid value!", "", JOptionPane.PLAIN_MESSAGE);

            }
        });

        resetGame.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(this, "Do you really want to reset the game?", "Reset Game?", JOptionPane.YES_NO_OPTION);
            if(choice == JOptionPane.YES_OPTION){
                gameRef.getGame().reset();
                resetGame.setEnabled(false);
                startGame.setEnabled(true);
                gameRef.getEastPanels().getBets().disableAllFields();
                gameRef.getCenterPanels().getRollButton().setEnabled(false);
                gameRef.getEastPanels().getBank().enableAllFields();
                gameRef.getEastPanels().getBank().getBankField().setText(String.valueOf(gameRef.getGame().getBank()));
                gameRef.getEastPanels().getBets().setBetField(gameRef.getGame().getBet());
                gameRef.getCenterPanels().getRoll().wipeFields();
                gameRef.getCenterPanels().getPointField().setText(String.valueOf(""));
            }
        });

    }

    void startCraps(){
        if(!gameRef.getGame().equals("")) {
            gameRef.getGame().setPoint(-1);
            gameRef.getGame().setGameStarted(true);
            System.out.println("Game Started");
            gameRef.getEastPanels().getBets().enableAllFields();
            gameRef.getCenterPanels().getRollButton().setEnabled(true);
        }
    }

}
