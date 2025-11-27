package SkillBuilders;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.Font;
import java.awt.Color;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.SystemColor;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;

public class Demo30P3 {

	private JFrame frame;
	private JTextField FN;
	private JTextField LN;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Demo30P3 window = new Demo30P3();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Demo30P3() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() 
	{
		ImageIcon cresent = new ImageIcon("../Chapter10/src/SkillBuilders/CHHSLogo.png");
		
		
		
		
		frame = new JFrame();
		frame.setBounds(100, 100, 540, 577);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBounds(0, 0, 528, 538);
		frame.getContentPane().add(panel);
		panel.setLayout(null);
		
		FN = new JTextField();
		FN.addKeyListener(new KeyAdapter()
		{
			@Override
			public void keyTyped(KeyEvent e)
			{
				if(FN.getText().equals("First Name"))
					FN.setText("");
				
			}
		});
		FN.setForeground(new Color(255, 128, 192));
		FN.setFont(new Font("Tahoma", Font.PLAIN, 20));
		FN.setText("First Name");
		FN.setBounds(27, 27, 151, 29);
		panel.add(FN);
		FN.setColumns(10);
		
		LN = new JTextField();
		LN.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) 
			{
				if(LN.getText().equals("Last Name"))
					LN.setText("");
			}
		});
		LN.setForeground(new Color(255, 128, 192));
		LN.setFont(new Font("Tahoma", Font.PLAIN, 20));
		LN.setText("Last Name");
		LN.setColumns(10);
		LN.setBounds(231, 27, 133, 29);
		panel.add(LN);
		
		JComboBox Grades = new JComboBox();
		Grades.setForeground(new Color(255, 0, 128));
		Grades.setFont(new Font("Tahoma", Font.PLAIN, 15));
		Grades.setModel(new DefaultComboBoxModel(new String[] {"Select Grade Level", "12", "8", "3", "0"}));
		Grades.setBounds(27, 91, 151, 29);
		panel.add(Grades);
		
		JComboBox Grades_1 = new JComboBox();
		Grades_1.setModel(new DefaultComboBoxModel(new String[] {"Select School", "Crescent Hieghts", "Bishop macnally", "Lacome"}));
		Grades_1.setForeground(new Color(255, 0, 128));
		Grades_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		Grades_1.setBounds(241, 91, 123, 29);
		panel.add(Grades_1);
		
		JTextArea DISP = new JTextArea();
		DISP.setBackground(new Color(255, 175, 175));
		DISP.setForeground(new Color(0, 0, 0));
		DISP.setBounds(27, 158, 337, 130);
		panel.add(DISP);
		
		JButton Submit = new JButton("SUBMIT");
		Submit.setForeground(new Color(252, 3, 115));
		Submit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) 
			{
				ImageIcon cresent = new ImageIcon("../Chapter10/src/SkillBuilders/CHHSLogo.png");
				JLabel image = new JLabel("");
				image.setBounds(62, 323, 379, 204);
				panel.add(image);
				
				String grade="";
				String School="";
				
				String firstN = FN.getText();
				String lastN = LN.getText();

				if(Grades.getSelectedItem().equals("12"))
				{
					grade = "12";
				
				}
				else if (Grades.getSelectedItem().equals("8"))
				{
					grade ="8";
				}
				else
				{
					grade ="3";
				
				}
				
				
				if(Grades_1.getSelectedItem().equals("Crescent Hieghts"))
				{
					School = "Crescent Hieghts";
				    image.setIcon(cresent);
				}
				else if (Grades_1.getSelectedItem().equals("Bishop macnally"))
				{
					School ="Bishop macnally";
				}
				else
				{
					School = "Lacome";
				
				}
				
				
				
				DISP.setText(firstN + " " + lastN
						+ " is in grade "+ grade+ " and goes to " + School );
			}
		});
		Submit.setFont(new Font("Tahoma", Font.PLAIN, 19));
		Submit.setBounds(374, 27, 132, 261);
		panel.add(Submit);
		
		JLabel image = new JLabel("");
		image.setForeground(new Color(255, 215, 235));
		image.setBackground(new Color(255, 215, 235));
		image.setBounds(27, 299, 479, 226);
		panel.add(image);
	}
}
