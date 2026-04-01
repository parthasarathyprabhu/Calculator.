import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class calculator {

    int boardwidth = 360;
    int boardHeight = 540;

    Color customLightGray = new Color(212,212,210);
    Color customDarkGray = new Color(80,80,80);
    Color customBlack = new Color(28,28,28);
    Color customOrange = new Color(235,149,0);

    String[] buttonValues = {
            "AC","+/-","%","÷",
            "7","8","9","×",
            "4","5","6","-",
            "1","2","3","+",
            "0",".","√","="
    };

    String[] rightSymbols = {"÷","×","-","+","="};
    String[] topSymbols = {"AC","+/-","%"};

    JFrame frame = new JFrame("Calculator");
    JLabel displayJLabel = new JLabel("0");
    JPanel displayPanel = new JPanel();
    JPanel buttonsPanel = new JPanel();

    String A="0";
    String operator=null;
    String B=null;

    calculator(){

        frame.setSize(boardwidth,boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        displayJLabel.setBackground(customBlack);
        displayJLabel.setForeground(Color.white);
        displayJLabel.setFont(new Font("Arial",Font.PLAIN,80));
        displayJLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayJLabel.setOpaque(true);

        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayJLabel);

        frame.add(displayPanel,BorderLayout.NORTH);

        buttonsPanel.setLayout(new GridLayout(5,4));
        buttonsPanel.setBackground(customBlack);

        frame.add(buttonsPanel);

        for(int i=0;i<buttonValues.length;i++){

            String buttonValue = buttonValues[i];
            JButton button = new JButton(buttonValue);

            button.setFont(new Font("Arial",Font.PLAIN,30));
            button.setFocusable(false);
            button.setBorder(new LineBorder(customBlack));

            if(Arrays.asList(topSymbols).contains(buttonValue)){
                button.setBackground(customLightGray);
                button.setForeground(customBlack);
            }
            else if(Arrays.asList(rightSymbols).contains(buttonValue)){
                button.setBackground(customOrange);
                button.setForeground(Color.white);
            }
            else{
                button.setBackground(customDarkGray);
                button.setForeground(Color.white);
            }

            buttonsPanel.add(button);

            button.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){

                    JButton btn = (JButton)e.getSource();
                    String value = btn.getText();

                    if(value.equals("AC")){
                        clearAll();
                        displayJLabel.setText("0");
                    }

                    else if("0123456789".contains(value)){
                        if(displayJLabel.getText().equals("0"))
                            displayJLabel.setText(value);
                        else
                            displayJLabel.setText(displayJLabel.getText()+value);
                    }

                    else if(value.equals(".")){
                        if(!displayJLabel.getText().contains("."))
                            displayJLabel.setText(displayJLabel.getText()+".");
                    }

                    else if(Arrays.asList("÷","×","-","+").contains(value)){
                        operator=value;
                        A=displayJLabel.getText();
                        displayJLabel.setText("0");
                    }

                    else if(value.equals("=")){
                        B=displayJLabel.getText();

                        double numA=Double.parseDouble(A);
                        double numB=Double.parseDouble(B);

                        double result=0;

                        if(operator.equals("+")) result=numA+numB;
                        if(operator.equals("-")) result=numA-numB;
                        if(operator.equals("×")) result=numA*numB;
                        if(operator.equals("÷")) result=numA/numB;

                        displayJLabel.setText(removeZeroDecimal(result));
                    }
                }
            });
        }

        frame.setVisible(true);
    }

    void clearAll(){
        A="0";
        operator=null;
        B=null;
    }

    String removeZeroDecimal(double num){
        if(num%1==0) return Integer.toString((int)num);
        return Double.toString(num);
    }

    public static void main(String[] args){
        new calculator();
    }
}