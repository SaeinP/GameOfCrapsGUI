package org.example.CenterPanel;

import javax.swing.*;
import java.awt.*;

public class currentRoll extends JPanel {
    private centerPanel parent;

    private JLabel nameLabel;
    private JLabel diceone;
    private JLabel dicetwo;
    private JLabel total;


    private JTextField diceoneField;
    private JTextField dicetwoField;
    private JTextField totalField;


    JPanel innerPanel;
    JPanel spacer;

    public currentRoll(centerPanel parentPanel) {
        parent = parentPanel;
        nameLabel = new JLabel("Current Roll");
        innerPanel = new JPanel();
        innerPanel.add(diceone = new JLabel("Dice 1: "));
        innerPanel.add(diceoneField = new JTextField(10));



        innerPanel.add(dicetwo = new JLabel("Dice 2: "));

        innerPanel.add(dicetwoField = new JTextField(10));

        innerPanel.add(total = new JLabel("Total: "));
        innerPanel.add(totalField = new JTextField(10));

        diceoneField.setEditable(false);
        dicetwoField.setEditable(false);
        totalField.setEditable(false);

        innerPanel.setMaximumSize(new Dimension(100, 100));

        spacer = new JPanel();
        spacer.setMaximumSize(new Dimension(200, 40));

        this.setLayout(new BorderLayout());
        this.add(nameLabel, BorderLayout.NORTH);

        this.add(innerPanel, BorderLayout.CENTER);
        this.setMaximumSize(new Dimension(200, 100));
        this.setBorder(BorderFactory.createLineBorder(Color.WHITE));

        nameLabel.setHorizontalAlignment(SwingConstants.LEFT);


    }



    public void setDicetwoField(int dice) {
        this.dicetwoField.setText(String.valueOf(dice));
    }

    public void setTotalField(int total) {
        this.totalField.setText(String.valueOf(total));
    }

    public void setDiceOneField(int diceuno) {
        this.diceoneField.setText(String.valueOf(diceuno));
    }

    public void wipeFields(){
        diceoneField.setText("");
        dicetwoField.setText("");
        totalField.setText("");

    }


}
