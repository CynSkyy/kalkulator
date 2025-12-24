
package Pertemuan8;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class Kalkuator extends JFrame implements ActionListener{
    
    JFrame frame = new JFrame();
    
    JLabel hasil = new JLabel("",JLabel.RIGHT);
    JButton angka1 = new JButton("1");
    JButton angka2 = new JButton("2");
    JButton angka3 = new JButton("3");
    JButton angka4 = new JButton("4");
    JButton angka5 = new JButton("5");
    JButton angka6 = new JButton("6");
    JButton angka7 = new JButton("7");
    JButton angka8 = new JButton("8");
    JButton angka9 = new JButton("9");
    JButton tambah = new JButton("+");
    JButton kurang = new JButton("-");
    JButton kali = new JButton("x");
    JButton bagi = new JButton("/");
    JButton modulus = new JButton("%");
    JButton samadengan = new JButton("=");
    JTextField contoh = new JTextField();
    
    double num1 = 0;
    double num2 = 0;
    String operator = "";
    double r = 0;
    
    public Kalkuator(){
        createframe();
        
        hasil.setBounds(10,10 , 250, 40);
        frame.add(hasil);
        
        angka1.setBounds(10, 40, 50, 30);
        frame.add(angka1);   
        
        angka2.setBounds(60, 40, 50, 30);
        frame.add(angka2);
        
        angka3.setBounds(110, 40, 50, 30);
        frame.add(angka3);
        
        tambah.setBounds(160, 40, 50, 30);
        frame.add(tambah);
        
        kali.setBounds(210, 40, 50, 30);
        frame.add(kali);
        
        angka4.setBounds(10, 70, 50, 30);
        frame.add(angka4);
        
        angka5.setBounds(60, 70, 50, 30);
        frame.add(angka5);
        
        angka6.setBounds(110, 70, 50, 30);
        frame.add(angka6);
        
        kurang.setBounds(160, 70, 50, 30);
        frame.add(kurang);
        
        bagi.setBounds(210, 70, 50, 30);
        frame.add(bagi);
        
        angka7.setBounds(10, 100, 50, 30);
        frame.add(angka7);
        
        angka8.setBounds(60, 100, 50, 30);
        frame.add(angka8);
        
        angka9.setBounds(110, 100, 50, 30);
        frame.add(angka9);
        
        modulus.setBounds(160, 100, 50, 30);
        frame.add(modulus);
        
        samadengan.setBounds(210, 100, 50, 30);
        frame.add(samadengan);
        
        angka1.addActionListener(this);
        angka2.addActionListener(this);
        angka3.addActionListener(this);
        angka4.addActionListener(this);
        angka5.addActionListener(this);
        angka6.addActionListener(this);
        angka7.addActionListener(this);
        angka8.addActionListener(this);
        angka9.addActionListener(this);
        tambah.addActionListener(this);
        kurang.addActionListener(this);
        kali.addActionListener(this);
        bagi.addActionListener(this);
        modulus.addActionListener(this);
        samadengan.addActionListener(this);
        
    }
    
    public void createframe(){
        frame.setLayout(null);
        frame.setTitle("KALKULATOR SEDERHANA");
        frame.setSize(350, 500);
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == angka1) hasil.setText(hasil.getText() + "1");
        if(e.getSource() == angka2) hasil.setText(hasil.getText() + "2");
        if(e.getSource() == angka3) hasil.setText(hasil.getText() + "3");
        if(e.getSource() == angka4) hasil.setText(hasil.getText() + "4");
        if(e.getSource() == angka5) hasil.setText(hasil.getText() + "5");
        if(e.getSource() == angka6) hasil.setText(hasil.getText() + "6");
        if(e.getSource() == angka7) hasil.setText(hasil.getText() + "7");
        if(e.getSource() == angka8) hasil.setText(hasil.getText() + "8");
        if(e.getSource() == angka9) hasil.setText(hasil.getText() + "9");
        
        
        if(e.getSource() == tambah){
            num1 = Double.parseDouble(hasil.getText());
            operator = "+";
            hasil.setText("");
        }
        if(e.getSource() == kurang){
            num1 = Double.parseDouble(hasil.getText());
            operator = "-";
            hasil.setText("");
        }
        if(e.getSource() == kali){
            num1 = Double.parseDouble(hasil.getText());
            operator = "x";
            hasil.setText("");
        }
        if(e.getSource() == bagi){
            num1 = Double.parseDouble(hasil.getText());
            operator = "/";
            hasil.setText("");
        }
        if(e.getSource() == modulus){
            num1 = Double.parseDouble(hasil.getText());
            operator = "%";
            hasil.setText("");
        }
        
        if(e.getSource()== samadengan){
            num2 = Double.parseDouble(hasil.getText());
            r = 0;
            
            switch (operator){
                case "+" -> r = num1 + num2;
                case "-" -> r = num1 - num2;
                case "x" -> r = num1 * num2;
                case "/" -> r = num1 / num2;
                case "%" -> r = num1 % num2;
            
            }
            hasil.setText(String.valueOf(r));
        }
        
        

        
    }
    
}
