import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class Calculator implements ActionListener {
      
      boolean isOperatorClicked = false;
      boolean isAddition = false;
      boolean isDevision = false;
      boolean isMultiplication = false;
      boolean isDeduction = false;

      String oldValue;

      JFrame jf;
      JLabel displayLabel;
      JButton sevenButton;
      JButton eightButton;
      JButton nineButton;
      JButton addButton;
      JButton fourButton;
      JButton fiveButton;
      JButton sixButton;
      JButton deductButton;
      JButton oneButton;
      JButton twoButton;
      JButton threeButton;
      JButton multiplyButton;
      JButton cancelButton;
      JButton zeroButton;
      JButton calculateButton;
      JButton devideButton;
      
      @SuppressWarnings("LeakingThisInConstructor")
      public Calculator() {
            jf = new JFrame("Calculator");
            jf.setLayout(null);
            jf.setSize(600, 600);
            jf.setLocation(200, 150);

            displayLabel = new JLabel();
            displayLabel.setBounds(125, 20, 350, 50);
            displayLabel.setBorder(BorderFactory.createLineBorder(Color.white, 2, true));
            displayLabel.setFont(new Font("Arial", Font.PLAIN, 25));
            displayLabel.setBackground(Color.gray);
            displayLabel.setOpaque(true);
            displayLabel.setHorizontalAlignment(SwingConstants.RIGHT);
            displayLabel.setForeground(Color.white);
            jf.add(displayLabel);

            sevenButton = new JButton("7");
            sevenButton.setBounds(80, 110, 80, 80);
            sevenButton.setFont(new Font("Arial", Font.PLAIN, 40));
            sevenButton.addActionListener(this);
            jf.add(sevenButton);

            eightButton = new JButton("8");
            eightButton.setBounds(200, 110, 80, 80);
            eightButton.setFont(new Font("Arial", Font.PLAIN, 40));
            eightButton.addActionListener(this);
            jf.add(eightButton);

            nineButton = new JButton("9");
            nineButton.setBounds(320, 110, 80, 80);
            nineButton.setFont(new Font("Arial", Font.PLAIN, 40));
            nineButton.addActionListener(this);
            jf.add(nineButton);

            addButton = new JButton("+");
            addButton.setBounds(440, 210, 80, 80);
            addButton.setFont(new Font("Arial", Font.PLAIN, 40));
            addButton.addActionListener(this);
            jf.add(addButton);

            fourButton = new JButton("4");
            fourButton.setBounds(80, 210, 80, 80);
            fourButton.setFont(new Font("Arial", Font.PLAIN, 40));
            fourButton.addActionListener(this);
            jf.add(fourButton);

            fiveButton = new JButton("5");
            fiveButton.setBounds(200, 210, 80, 80);
            fiveButton.setFont(new Font("Arial", Font.PLAIN, 40));
            fiveButton.addActionListener(this);
            jf.add(fiveButton);

            sixButton = new JButton("6");
            sixButton.setBounds(320, 210, 80, 80);
            sixButton.setFont(new Font("Arial", Font.PLAIN, 40));
            sixButton.addActionListener(this);
            jf.add(sixButton);

            deductButton = new JButton("-");
            deductButton.setBounds(440, 310, 80, 80);
            deductButton.setFont(new Font("Arial", Font.PLAIN, 40));
            deductButton.addActionListener(this);
            jf.add(deductButton);

            oneButton = new JButton("1");
            oneButton.setBounds(80, 310, 80, 80);
            oneButton.setFont(new Font("Arial", Font.PLAIN, 40));
            oneButton.addActionListener(this);
            jf.add(oneButton);

            twoButton = new JButton("2");
            twoButton.setBounds(200, 310, 80, 80);
            twoButton.setFont(new Font("Arial", Font.PLAIN, 40));
            twoButton.addActionListener(this);
            jf.add(twoButton);

            threeButton = new JButton("3");
            threeButton.setBounds(320, 310, 80, 80);
            threeButton.setFont(new Font("Arial", Font.PLAIN, 40));
            threeButton.addActionListener(this);
            jf.add(threeButton);

            multiplyButton = new JButton("*");
            multiplyButton.setBounds(440, 110, 80, 80);
            multiplyButton.setFont(new Font("Arial", Font.PLAIN, 40));
            multiplyButton.addActionListener(this);
            jf.add(multiplyButton);

            cancelButton = new JButton("C");
            cancelButton.setBounds(80, 410, 80, 80);
            cancelButton.setFont(new Font("Arial", Font.PLAIN, 40));
            cancelButton.setBackground(Color.RED);
            cancelButton.addActionListener(this);
            jf.add(cancelButton);

            zeroButton = new JButton("0");
            zeroButton.setBounds(200, 410, 80, 80);
            zeroButton.setFont(new Font("Arial", Font.PLAIN, 40));
            zeroButton.addActionListener(this);
            jf.add(zeroButton);

            calculateButton = new JButton("=");
            calculateButton.setBounds(320, 410, 80, 80);
            calculateButton.setFont(new Font("Arial", Font.PLAIN, 40));
            calculateButton.setBackground(Color.GREEN);
            calculateButton.addActionListener(this);
            jf.add(calculateButton);

            devideButton = new JButton("/");
            devideButton.setBounds(440, 410, 80, 80);
            devideButton.setFont(new Font("Arial", Font.PLAIN, 40));
            devideButton.addActionListener(this);
            jf.add(devideButton);

            jf.setVisible(true);
            jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      }

      public static void main(String[] args) {
          new Calculator();
      }

      @Override
      public void actionPerformed(ActionEvent e) {

            if (e.getSource() == sevenButton) {
                  if (isOperatorClicked) {
                        displayLabel.setText("7");
                        isOperatorClicked = false;
                  } else {
                        displayLabel.setText(displayLabel.getText() + "7");
                  }

            } else if (e.getSource() == eightButton) {
                  if (isOperatorClicked) {
                        displayLabel.setText("8");
                        isOperatorClicked = false;
                  } else {

                        displayLabel.setText(displayLabel.getText() + "8");
                  }

            } else if (e.getSource() == nineButton) {
                  if (isOperatorClicked) {
                        displayLabel.setText("9");
                        isOperatorClicked = false;
                  } else {

                        displayLabel.setText(displayLabel.getText() + "9");
                  }

            } else if (e.getSource() == fourButton) {
                  if (isOperatorClicked) {
                        displayLabel.setText("4");
                        isOperatorClicked = false;
                  } else {
                        displayLabel.setText(displayLabel.getText() + "4");
                  }

            } else if (e.getSource() == fiveButton) {
                  if (isOperatorClicked) {
                        displayLabel.setText("5");
                        isOperatorClicked = false;
                  } else {
                        displayLabel.setText(displayLabel.getText() + "5");
                  }

            } else if (e.getSource() == sixButton) {
                  if (isOperatorClicked) {
                        displayLabel.setText("6");
                        isOperatorClicked = false;
                  } else {
                        displayLabel.setText(displayLabel.getText() + "6");
                  }

            } else if (e.getSource() == oneButton) {
                  if (isOperatorClicked) {
                        displayLabel.setText("1");
                        isOperatorClicked = false;
                  } else {
                        displayLabel.setText(displayLabel.getText() + "1");
                  }

            } else if (e.getSource() == twoButton) {
                  if (isOperatorClicked) {
                        displayLabel.setText("2");
                        isOperatorClicked = false;
                  } else {
                        displayLabel.setText(displayLabel.getText() + "2");
                  }

            } else if (e.getSource() == threeButton) {
                  if (isOperatorClicked) {
                        displayLabel.setText("3");
                        isOperatorClicked = false;
                  } else {
                        displayLabel.setText(displayLabel.getText() + "3");
                  }

            } else if (e.getSource() == addButton) {
                  isOperatorClicked = true;
                  isAddition = true;
                  oldValue = displayLabel.getText();

            } else if (e.getSource() == deductButton) {
                  isOperatorClicked = true;
                  isDeduction = true;
                  oldValue = displayLabel.getText();

            } else if (e.getSource() == multiplyButton) {
                  isOperatorClicked = true;
                  isMultiplication = true;
                  oldValue = displayLabel.getText();

            } else if (e.getSource() == devideButton) {
                  isOperatorClicked = true;
                  isDevision = true;
                  oldValue = displayLabel.getText();
            } else if (e.getSource() == calculateButton) {
                  String newValue = displayLabel.getText();

                  if (isAddition) {
                        float oldValueF = Float.parseFloat(oldValue);
                        float newValueF = Float.parseFloat(newValue);

                        float result = oldValueF + newValueF;

                        displayLabel.setText(result + "");
                        isAddition = false;

                  } else if (isDevision) {
                        float oldValueF = Float.parseFloat(oldValue);
                        float newValueF = Float.parseFloat(newValue);

                        float result = oldValueF / newValueF;

                        displayLabel.setText(result + "");
                        isDevision = false;

                  } else if (isMultiplication) {
                        float oldValueF = Float.parseFloat(oldValue);
                        float newValueF = Float.parseFloat(newValue);

                        float result = oldValueF * newValueF;

                        displayLabel.setText(result + "");
                        isMultiplication = false;

                  } else if (isDeduction) {
                        float oldValueF = Float.parseFloat(oldValue);
                        float newValueF = Float.parseFloat(newValue);

                        float result = oldValueF - newValueF;

                        displayLabel.setText(result + "");
                        isDeduction = false;
                  }
            } else if (e.getSource() == zeroButton) {
                  displayLabel.setText(displayLabel.getText() + "0");
            } else if (e.getSource() == cancelButton) {
                  displayLabel.setText("");
            }
      }
}