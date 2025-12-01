package org.example.EastPanel;

import javax.swing.*;
import java.awt.*;

public class betsPanel extends JPanel {

    private EastPanels parentPanel;

    private JTextField betField;

    private JLabel dollarSign;
    private JLabel betSign;

    private JPanel inputInnerPanel;
    private JPanel buttonPanel;

    private JButton oneBet;
    private JButton fiveBet;
    private JButton tenBet;
    private JButton fiftyBet;
    private JButton hundredBet;
    private JButton fiveHundredBet;
    private JButton incrementBut;

    private boolean increment;


    betsPanel(EastPanels eastPanel){
        increment = true;
        parentPanel = eastPanel;
        this.setMaximumSize(new Dimension(170, 300));
        this.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        this.setLayout(new BorderLayout());
        setUpBets();
        betField.setText(String.valueOf(0));
        betField.setEditable(false);
        addListeners();

    }

    private void setUpBets() {
        dollarSign = new JLabel("$");
        betSign = new JLabel("Bet");
        betField = new JTextField(10);
        inputInnerPanel = new JPanel();
        setUpButton();
        betSign.setHorizontalAlignment(SwingConstants.LEFT);

        this.add(betSign, BorderLayout.NORTH);

        this.add(inputInnerPanel, BorderLayout.CENTER);

        inputInnerPanel.add(dollarSign);
        inputInnerPanel.add(betField);
        inputInnerPanel.add(buttonPanel);
    }

    private void setUpButton(){
        oneBet = new JButton("+ $1");
        oneBet.setAlignmentX(Component.CENTER_ALIGNMENT);
        fiveBet = new JButton("+ $5");
        fiveBet.setAlignmentX(Component.CENTER_ALIGNMENT);
        tenBet = new JButton("+ $10");
        tenBet.setAlignmentX(Component.CENTER_ALIGNMENT);
        fiftyBet = new JButton("+ $50");
        fiftyBet.setAlignmentX(Component.CENTER_ALIGNMENT);
        hundredBet = new JButton("+ $100");
        hundredBet.setAlignmentX(Component.CENTER_ALIGNMENT);
        fiveHundredBet = new JButton("+ $500");
        fiveHundredBet.setAlignmentX(Component.CENTER_ALIGNMENT);
        incrementBut = new JButton("+/-");
        incrementBut.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.add(oneBet);
        buttonPanel.add(fiveBet);
        buttonPanel.add(tenBet);
        buttonPanel.add(fiftyBet);
        buttonPanel.add(hundredBet);
        buttonPanel.add(fiveHundredBet);
        buttonPanel.add(incrementBut);

    }

    public void enableAllFields(){
        oneBet.setEnabled(true);
        fiveBet.setEnabled(true);
        tenBet.setEnabled(true);
        fiftyBet.setEnabled(true);
        hundredBet.setEnabled(true);
        fiveHundredBet.setEnabled(true);
        betField.setEnabled(true);
        incrementBut.setEnabled(true);
    }

    public void disableAllFields(){
        oneBet.setEnabled(false);
        fiveBet.setEnabled(false);
        tenBet.setEnabled(false);
        fiftyBet.setEnabled(false);
        hundredBet.setEnabled(false);
        fiveHundredBet.setEnabled(false);
        betField.setEnabled(false);
        incrementBut.setEnabled(false);

    }

    private void addListeners(){
        oneBet.addActionListener(e -> {

            int bet;
            if(increment) {
                bet = parentPanel.getGameRef().getGame().setBet(1);
            } else {
                bet = parentPanel.getGameRef().getGame().setBet(-1);

            }
            setBetField(bet);
        });
        fiveBet.addActionListener(e -> {

            int bet;
            if(increment) {
                bet = parentPanel.getGameRef().getGame().setBet(5);
            } else {
                bet = parentPanel.getGameRef().getGame().setBet(-5);

            }
            setBetField(bet);
        });
        tenBet.addActionListener(e -> {
            int bet;
            if(increment) {
                bet = parentPanel.getGameRef().getGame().setBet(10);
            } else {
                bet = parentPanel.getGameRef().getGame().setBet(-10);

            }
            setBetField(bet);
        });
        fiftyBet.addActionListener(e -> {
            int bet;
            if(increment) {
                bet = parentPanel.getGameRef().getGame().setBet(50);
            } else {
                bet = parentPanel.getGameRef().getGame().setBet(-50);

            }
            setBetField(bet);
        });
        hundredBet.addActionListener(e -> {
            int bet;

            if(increment) {
                bet = parentPanel.getGameRef().getGame().setBet(100);
            } else {
                bet = parentPanel.getGameRef().getGame().setBet(-100);

            }
            setBetField(bet);
        });
        fiveHundredBet.addActionListener(e -> {
            int bet;

            if(increment) {
                bet = parentPanel.getGameRef().getGame().setBet(500);
            } else {
                bet = parentPanel.getGameRef().getGame().setBet(-500);

            }
            setBetField(bet);
        });
        incrementBut.addActionListener(e -> {
            if(increment){
                increment = false;
                oneBet.setText("- $1");
                fiveBet.setText("- $5");
                tenBet.setText("- $10");
                fiftyBet.setText("- $50");
                hundredBet.setText("- $100");
                fiveHundredBet.setText("- $500");
            } else {
                increment = true;
                oneBet.setText("+ $1");
                fiveBet.setText("+ $5");
                tenBet.setText("+ $10");
                fiftyBet.setText("+ $50");
                hundredBet.setText("+ $100");
                fiveHundredBet.setText("+ $500");

            }
            });
    }

    public void setBetField(int bet){
        betField.setText(String.valueOf(bet));

    }

}
