package org.example.EastPanel;

import javax.swing.*;
import java.awt.*;

public class bankPanel extends JPanel {

    private JPanel innerBankPanel;

    private JPanel inputInnerPanel;

    private JLabel bankTextLabel;
    private JLabel dollarSign;


    private JTextField bankField;

    private JButton setBankButton;
    private EastPanels eastPanels;

    bankPanel(EastPanels parentPanel){
        eastPanels = parentPanel;
        this.setLayout(new BorderLayout());
        this.setMaximumSize(new Dimension(150, 150));
        this.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        setBankUp();
        addListeners();

    }
    // I just made it like this so it looks cleaner idk if Ima continue like this though...
    private void setBankUp(){
        bankTextLabel = new JLabel("Bank");
        dollarSign = new JLabel("$ ");
        bankField = new JTextField(10);
        innerBankPanel = new JPanel();
        setBankButton = new JButton("Set Bank");

        bankTextLabel.setHorizontalAlignment(SwingConstants.LEFT);
        inputInnerPanel = new JPanel();




        inputInnerPanel.add(dollarSign);
        inputInnerPanel.add(bankField);
        innerBankPanel.add(inputInnerPanel);
        innerBankPanel.add(setBankButton);



        this.add(innerBankPanel,BorderLayout.CENTER);
        this.add(bankTextLabel, BorderLayout.NORTH);

    }

    private void addListeners() {
        setBankButton.addActionListener(e -> {
            if(fieldVals() > 0) {
                setBankButton.setEnabled(false);
                bankField.setEditable(false);
                eastPanels.getGameRef().getGame().setBank(fieldVals());
            }

        });

    }

    private int fieldVals() throws IllegalArgumentException {

        if(bankField.getText().isEmpty()){
            throw new IllegalArgumentException();
        }

        try {
            return Integer.parseInt(bankField.getText());
        }  catch (NumberFormatException e) {
            throw new IllegalArgumentException("You can't do that!");
        }
    }

    public void enableAllFields() {
        bankField.setEnabled(true);
        bankField.setEditable(true);
        inputInnerPanel.setEnabled(true);
        setBankButton.setEnabled(true);
    }
    public void disableAllFields() {
        bankField.setEnabled(false);
        inputInnerPanel.setEnabled(false);
        setBankButton.setEnabled(false);
    }

    public JTextField getBankField() {
        return bankField;
    }
}
