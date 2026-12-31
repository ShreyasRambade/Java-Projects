import javax.swing.*;
import java.awt.*;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;
import javax.swing.border.MatteBorder;
import javax.swing.JPanel;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;

public class ProductStore3 {
    JFrame f;
    
    ProductStore3(){
        JPanel panel=new JPanel();
        panel.setBounds(120,20,300,200);
        panel.setBackground(Color.BLUE);
        JFrame f=new JFrame("Shop");
        JLabel l1,l2,l3;
        l1=new JLabel("----Welcome to our Shop----");
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("Arial",Font.BOLD,24));
        l1.setBounds(150,20,200,30);
        l2=new JLabel("How may i help you\n");
        l2.setFont(new Font("Arial",Font.BOLD,20));
        l2.setBounds(170,70,120,30);
        l3=new JLabel("Our Product Categories:\n");
        l3.setFont(new Font("Arial",Font.BOLD,18));
        l3.setBounds(80,120,200,30);
        JPanel line=new JPanel();
        line.setBorder(new MatteBorder(2,0,0,0,Color.BLACK));

        panel.add(l1);
        panel.add(l2);
        panel.add(l3);
        f.add(panel);
        f.add(line);
        f.setLayout(null);
        f.setSize(600,350);
        f.setVisible(true);
    }
    public static void main(String args[]){
        new ProductStore3();
    }

        

    
  


}
